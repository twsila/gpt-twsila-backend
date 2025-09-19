package com.twsila.security.authentication.service;

import com.twsila.common.exception_handler.errorMessage.TwsilaErrorCodes;
import com.twsila.common.exception_handler.exception.GeneralValidationException;
import com.twsila.security.authentication.dto.AccessTokenDto;
import com.twsila.security.authentication.dto.GeneralLoginResponseDto;
import com.twsila.security.authentication.dto.LoginRequestDto;
import com.twsila.security.authentication.entity.TokenDetails;
import com.twsila.security.authentication.model.BusinessOwnerUserDetails;
import com.twsila.security.authentication.model.DriverUserDetails;
import com.twsila.security.authentication.model.PassengerUserDetails;
import com.twsila.security.authentication.util.JwtTokenUtils;
import com.twsila.persistence.service.devicehandling.MobileDeviceHandlingService;
//import com.twsila.common.service.RedisUserService;
import com.twsila.common.enums.UserType;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.log4j.Log4j2;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpHeaders;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.util.Optional;
import java.util.Set;
import java.util.UUID;

@Service
@Log4j2
@RequiredArgsConstructor
@Transactional
public class AuthService {
    private final AuthenticationManager authManager;
    private final TokenDetailsService tokenDetailsService;
    private final JwtTokenUtils jwtTokenUtils;
    private final MobileDeviceHandlingService mobileDeviceHandlingService;
    private final HttpServletRequest request;
    private final TokenBlacklistService tokenBlacklistService;
    @Value("${jwt.access-token.expiration}")
    private String tokenExpirationTime;

    public GeneralLoginResponseDto login(LoginRequestDto loginRequest) {
        String login = loginRequest.getLogin();
        String password = loginRequest.getPassword();
        Authentication authentication = authManager.authenticate(
                new UsernamePasswordAuthenticationToken(login, !StringUtils.isEmpty(password) ? password : login));

        log.debug("Valid userDetails credentials.");

        SecurityContextHolder.getContext().setAuthentication(authentication);
        log.debug("SecurityContextHolder updated. [login={}]", login);
        Long userId = getUserId(authentication);
        TokenDetails tokenInfo = createLoginToken(loginRequest, userId);
        return GeneralLoginResponseDto.builder()
                .user(authentication.getPrincipal())
                .mobileUserDevice(tokenInfo.getMobileUserDevice())
                .webUserDevice(tokenInfo.getWebUserDevice())
                .tokenExpirationTime(tokenExpirationTime)
                .accessToken(tokenInfo.getAccessToken())
                .refreshToken(tokenInfo.getRefreshToken())
                .build();
    }

    private Long getUserId(Authentication authentication) {
        Long userId = -1L;
        UserType userType = null;
        try {
            userType = UserType.valueOf(request.getHeader("User-Type"));
        } catch (Exception exception) {
            log.error("User-Type is not correctly injected in header");
        }
        if (userType == UserType.DRIVER) {
            userId = ((DriverUserDetails) authentication.getPrincipal()).driver().getId();
        } else if (userType == UserType.PASSENGER) {
            userId = ((PassengerUserDetails) authentication.getPrincipal()).passenger().getPassengerId();
        } else if (userType == UserType.BUSINESS_OWNER) {
            userId = ((BusinessOwnerUserDetails) authentication.getPrincipal()).businessOwner().getId();
        }
        return userId;
    }


    public TokenDetails createLoginToken(LoginRequestDto loginRequestDto, Long userId) {
        String userAgent = request.getHeader(HttpHeaders.USER_AGENT);
        UserType userType = UserType.valueOf(request.getHeader("User-Type"));
//			InetAddress ip = null;
//			try {
//				ip = InetAddress.getLocalHost();
//			} catch (UnknownHostException e) {
//				e.printStackTrace();
//			}
        String login = loginRequestDto.getLogin();
        String accessTokenId = UUID.randomUUID().toString();
        String accessToken = JwtTokenUtils.generateToken(login, accessTokenId, false);
        log.info("Access token created. [tokenId={}]", accessTokenId);

        String refreshTokenId = UUID.randomUUID().toString();
        String refreshToken = JwtTokenUtils.generateToken(login, refreshTokenId, true);
        log.info("Refresh token created. [tokenId={}]", accessTokenId);

        //tokenDetails.setLocalIpAddress(ip.getHostAddress());
        //tokenDetails.setRemoteIpAddress(httpRequest.getRemoteAddr());
        // tokenDetails.setLoginInfo(createLoginInfoFromRequestUserAgent());
        return tokenDetailsService.cleanAndSave(TokenDetails
                .builder()
                .userId(userId)
                .mobileUserDevice(mobileDeviceHandlingService.saveUserDevice(loginRequestDto.getMobileUserDeviceDTO(), userId))
                .webUserDevice(null)
                .accessToken(accessToken)
                .refreshToken(refreshToken)
                .userType(userType)
                .creationDate(String.valueOf(System.currentTimeMillis()))
                .build());
    }

    public AccessTokenDto refreshAccessToken(String refreshToken) {
        if (jwtTokenUtils.isTokenExpired(refreshToken)) {
            logoutUser(refreshToken);
            throw new GeneralValidationException(TwsilaErrorCodes.REFRESH_TOKEN_EXPIRED);
        }
        String userName = jwtTokenUtils.getUserNameFromToken(refreshToken);
        Optional<TokenDetails> token = tokenDetailsService.findByRefreshToken(refreshToken);
        if (token.isEmpty()) {
            throw new GeneralValidationException(TwsilaErrorCodes.REFRESH_TOKEN_INCORRECT);
        }
        String accessToken = JwtTokenUtils.generateToken(userName, UUID.randomUUID().toString(), false);
        token.get().setAccessToken(accessToken);
        tokenDetailsService.cleanAndSave(token.get());
        return new AccessTokenDto(accessToken);
    }

    public void logoutUser(String refreshToken) {
        TokenDetails tokenInfo = tokenDetailsService.findByRefreshToken(refreshToken).orElseThrow(
                () -> new GeneralValidationException("Token not found"));
        tokenDetailsService.deleteById(tokenInfo.getId());
        tokenBlacklistService.addTokenToBlacklist(tokenInfo.getAccessToken());
    }

    public void logoutUser(Long userId, UserType userType) {
        Set<TokenDetails> tokenDetailsSet = tokenDetailsService.findByUserIdAndUserType(userId, userType);
        tokenDetailsSet.forEach(tokenDetails -> {
            tokenDetailsService.deleteById(tokenDetails.getId());
            tokenBlacklistService.addTokenToBlacklist(tokenDetails.getAccessToken());
        });
    }
}
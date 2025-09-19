package com.twsila.security.authentication.controller;

import com.twsila.common.exception_handler.successHandling.TwsilaSuccessCodes;
import com.twsila.security.authentication.service.AuthService;
import com.twsila.security.authentication.dto.LoginRequestDto;
import com.twsila.security.authentication.dto.RefreshTokenDto;
import com.twsila.common.model.SuccessResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RequiredArgsConstructor
@RestController
@RequestMapping("/api/v1/auth")
public class AuthController {
    private final AuthService authService;

    @PostMapping("/login")
    public ResponseEntity<SuccessResponse> login(@RequestBody LoginRequestDto loginRequest) {
        return new ResponseEntity<>(
                new SuccessResponse(
                        authService.login(loginRequest),
                        TwsilaSuccessCodes.USER_LOGGED_IN), HttpStatus.OK);
    }

    @PostMapping("/refresh-token")
    public ResponseEntity<SuccessResponse> refreshAccessToken(@RequestBody RefreshTokenDto refreshTokenDto) {
        return new ResponseEntity<>(
                new SuccessResponse(
                        authService.refreshAccessToken(refreshTokenDto.getRefreshToken()),
                        TwsilaSuccessCodes.USER_LOGGED_IN), HttpStatus.CREATED);
    }

    @PostMapping("/logout")
    public ResponseEntity<SuccessResponse> logout(@RequestBody RefreshTokenDto refreshTokenDto) {
        authService.logoutUser(refreshTokenDto.getRefreshToken());
        return new ResponseEntity<>(
                new SuccessResponse(
                        null,
                        TwsilaSuccessCodes.USER_LOGGED_OUT), HttpStatus.OK);
    }
}

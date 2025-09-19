package com.twsila.security.authentication;

import com.twsila.security.authentication.service.TokenBlacklistService;
import com.twsila.security.authentication.service.UserService;
import com.twsila.security.authentication.util.JwtTokenUtils;
//import com.twsila.common.service.RedisUserService;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.log4j.Log4j2;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContext;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

@Log4j2
public class AuthFilter extends OncePerRequestFilter {

    @Autowired
    private UserService userService;

    @Autowired
    private TokenBlacklistService tokenBlacklistService;

    @Autowired
    private JwtTokenUtils jwtTokenUtils;

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {

        final String jwtTokenHeader = request.getHeader(HttpHeaders.AUTHORIZATION);
        log.info("Path is >> {}", request.getRequestURL());
//        if(jwtTokenHeader != null && redisUserService.tokenBlacklisted(jwtTokenHeader.substring("Bearer ".length()))){
//            response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
//            return;
//        }

        final SecurityContext securityContext = SecurityContextHolder.getContext();
        if (jwtTokenHeader != null && securityContext.getAuthentication() == null) {
            String jwtToken = jwtTokenHeader.substring("Bearer ".length());
            if (jwtTokenUtils.validateToken(jwtToken, request)) {
                String username = jwtTokenUtils.getUserNameFromToken(jwtToken);
                if (username != null) {
                    UserDetails userDetails = userService.loadUserByUsername(username);
                    if (jwtTokenUtils.isTokenValid(jwtToken, userDetails) &&
                            !tokenBlacklistService.getTokenBlacklist().contains(jwtTokenHeader.substring("Bearer ".length()))) {
                        UsernamePasswordAuthenticationToken authentication = new UsernamePasswordAuthenticationToken(
                                userDetails, null, userDetails.getAuthorities());
                        authentication.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));
                        SecurityContextHolder.getContext().setAuthentication(authentication);
                    }
                }
            }
        }
        filterChain.doFilter(request, response);
    }

//    protected boolean isSwaggerUrl(String url) {
//        return url.contains("swagger") || url.contains("api-docs") || url.contains("configuration/ui") || url.contains("webjars/")
//                || url.contains("swagger-resources") || url.contains("configuration/security") || url.contains("actuator");
//    }
}
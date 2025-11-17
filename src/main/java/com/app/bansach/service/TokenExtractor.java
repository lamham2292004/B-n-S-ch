package com.app.bansach.service;

import com.app.bansach.exception.AppException;
import com.app.bansach.exception.ErrorCode;
import jakarta.servlet.http.HttpServletRequest;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;

@Component
@Slf4j
public class TokenExtractor {
    private static final String HEADER_PREFIX = "Bearer ";
    private static final String AUTH_HEADER = "Authorization";

    public String extractTokenFromRequest(HttpServletRequest request) {
        String bearerToken = request.getHeader(AUTH_HEADER);

        if (!StringUtils.hasText(bearerToken)) {
            throw new AppException(ErrorCode.TOKEN_MISSING);
        }

        if (!bearerToken.startsWith(HEADER_PREFIX)) {
            throw new AppException(ErrorCode.TOKEN_INVALID);
        }

        String token = bearerToken.substring(HEADER_PREFIX.length());

        if (!StringUtils.hasText(token)) {
            throw new AppException(ErrorCode.TOKEN_MISSING);
        }

        return token;
    }
}

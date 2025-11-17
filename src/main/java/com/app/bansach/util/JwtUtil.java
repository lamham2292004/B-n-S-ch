package com.app.bansach.util;

import io.jsonwebtoken.*;
import io.jsonwebtoken.security.Keys;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import javax.crypto.SecretKey;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

@Component
@Slf4j
public class JwtUtil {

    @Value("${app.jwt.secret}")
    private String secret;

    @Value("${app.jwt.expiration}")
    private Long expiration;

    private SecretKey getSigningKey() {
        return Keys.hmacShaKeyFor(secret.getBytes());
    }

    /**
     * Tạo JWT token cho người dùng
     */
    public String generateToken(Long idNd, String taikhoan, String quyen ) {
        Map<String, Object> claims = new HashMap<>();
        claims.put("idNd", idNd);
        claims.put("taikhoan", taikhoan);
        claims.put("quyen", quyen);

        return Jwts.builder()
                .setClaims(claims)
                .setSubject(taikhoan)
                .setIssuedAt(new Date())
                .setExpiration(new Date(System.currentTimeMillis() + expiration))
                .signWith(getSigningKey(), SignatureAlgorithm.HS256)
                .compact();
    }

    /**
     * Lấy tài khoản từ token
     */
    public String getTaikhoanFromToken(String token) {
        return getClaimsFromToken(token).getSubject();
    }

    /**
     * Lấy ID người dùng từ token
     */
    public Long getIdNdFromToken(String token) {
        Claims claims = getClaimsFromToken(token);
        Object idNdObj = claims.get("idNd");

        if (idNdObj instanceof Number) {
            return ((Number) idNdObj).longValue();
        } else if (idNdObj instanceof String) {
            return Long.parseLong((String) idNdObj);
        }

        return null;
    }

    /**
     * Lấy quyền từ token
     */
    public String getQuyenFromToken(String token) {
        return (String) getClaimsFromToken(token).get("quyen");
    }

    /**
     * Validate token
     */
    public boolean validateToken(String token) {
        try {
            getClaimsFromToken(token);
            return !isTokenExpired(token);
        } catch (ExpiredJwtException e) {
            log.warn("Token expired: {}", e.getMessage());
            return false;
        } catch (UnsupportedJwtException e) {
            log.warn("Token unsupported: {}", e.getMessage());
            return false;
        } catch (MalformedJwtException e) {
            log.warn("Token malformed: {}", e.getMessage());
            return false;
        } catch (SecurityException e) {
            log.warn("Token signature invalid: {}", e.getMessage());
            return false;
        } catch (IllegalArgumentException e) {
            log.warn("Token empty: {}", e.getMessage());
            return false;
        }
    }

    /**
     * Kiểm tra token có hết hạn không
     */
    private boolean isTokenExpired(String token) {
        Date expiration = getClaimsFromToken(token).getExpiration();
        return expiration.before(new Date());
    }

    /**
     * Lấy tất cả claims từ token
     */
    private Claims getClaimsFromToken(String token) {
        return Jwts.parserBuilder()
                .setSigningKey(getSigningKey())
                .build()
                .parseClaimsJws(token)
                .getBody();
    }
}
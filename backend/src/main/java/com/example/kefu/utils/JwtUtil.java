package com.example.kefu.utils;

import io.jsonwebtoken.*;
import io.jsonwebtoken.security.Keys;

import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

public class JwtUtil {

    private static final String SECRET = "library-management-system-secret-key-2026-very-long-key-must-be-at-least-256-bits";
    private static final long EXPIRATION = 86400000L; // 24小时

    private static SecretKey getSigningKey() {
        return Keys.hmacShaKeyFor(SECRET.getBytes(StandardCharsets.UTF_8));
    }

    // 生成员工 token（UserServiceImpl 里调用的就是这个方法）
    public static String generateToken(Long userId, String userName, Integer roleId) {
        Map<String, Object> claims = new HashMap<>();
        claims.put("type", "staff");
        claims.put("userId", userId);
        claims.put("userName", userName);
        claims.put("roleId", roleId);

        return Jwts.builder()
                .claims(claims)
                .issuedAt(new Date())
                .expiration(new Date(System.currentTimeMillis() + EXPIRATION))
                .signWith(getSigningKey())
                .compact();
    }

    // 解析 token
    public static Claims parseToken(String token) {
        try {
            return Jwts.parser()
                    .verifyWith(getSigningKey())
                    .build()
                    .parseSignedClaims(token)
                    .getPayload();
        } catch (JwtException e) {
            return null;
        }
    }

    // 验证 token 是否有效
    public static boolean validateToken(String token) {
        return parseToken(token) != null;
    }

    // 从 token 里取 userId
    public static Long getUserId(String token) {
        Claims claims = parseToken(token);
        return claims != null ? claims.get("userId", Long.class) : null;
    }

    // 从 token 里取 roleId
    public static Integer getRoleId(String token) {
        Claims claims = parseToken(token);
        return claims != null ? claims.get("roleId", Integer.class) : null;
    }
}
package com.example.kefu.utils;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

public class BCryptUtil {
    private static final BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();

    // 加密密码（注册时用）
    public static String encode(String rawPassword) {
        return encoder.encode(rawPassword);
    }

    // 比对密码（登录时用）
    public static boolean matches(String rawPassword, String encodedPassword) {
        return encoder.matches(rawPassword, encodedPassword);
    }
}

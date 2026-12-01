package com.jia.springboot1.util;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

/**
 * 密码哈希工具：只使用 spring-security-crypto 中的 BCryptPasswordEncoder，
 * 不引入 Spring Security 的整套认证机制。
 */
public final class PasswordUtil {

    private static final BCryptPasswordEncoder ENCODER = new BCryptPasswordEncoder();

    private PasswordUtil() {
    }

    /** 把明文密码哈希为 BCrypt 字符串（60 字符，形如 $2a$10$...） */
    public static String encode(CharSequence rawPassword) {
        return ENCODER.encode(rawPassword);
    }

    /** 校验明文密码与已哈希密码是否匹配；encoded 不是哈希时直接返回 false */
    public static boolean matches(CharSequence rawPassword, String encodedPassword) {
        if (rawPassword == null || !isHashed(encodedPassword)) {
            return false;
        }
        return ENCODER.matches(rawPassword, encodedPassword);
    }

    /** 判断库中存的密码是否已经是 BCrypt 哈希（用于区分历史明文密码） */
    public static boolean isHashed(String password) {
        return password != null
                && (password.startsWith("$2a$")
                || password.startsWith("$2b$")
                || password.startsWith("$2y$"));
    }
}

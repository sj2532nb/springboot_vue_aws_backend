package com.dohui.user_service.global.email;

import java.security.SecureRandom;
import java.util.stream.Collectors;

public class TempPasswordGenerator {
    private static final String CHARS = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789!@#$";

    public static String generate(){
        SecureRandom random = new SecureRandom();

        return random.ints(10, 0, CHARS.length())
                .mapToObj(i -> String.valueOf(CHARS.charAt(i)))
                .collect(Collectors.joining());
    }
}

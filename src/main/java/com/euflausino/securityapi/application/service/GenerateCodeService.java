package com.euflausino.securityapi.application.service;

import java.security.SecureRandom;

public class GenerateCodeService {

    private static final String CHARS = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789";
    private static final SecureRandom random = new SecureRandom();

    public GenerateCodeService() {
    }

    public static String generate(int length) {
        StringBuilder token = new StringBuilder(length);

        for (int i = 0; i < length; i++) {
            int index = random.nextInt(CHARS.length());
            token.append(CHARS.charAt(index));
        }
        return token.toString();
    }
}

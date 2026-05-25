package com.example.myapplication.utils;

import java.util.regex.Pattern;

public class EmailValidator {

    // Паттерн: имя и домен - только маленькие буквы и цифры, домен верхнего уровня >2 символов
    private static final String EMAIL_PATTERN = "^[a-z0-9]+@[a-z0-9]+\\.[a-z]{3,}$";

    public static boolean isValidEmail(String email) {
        if (email == null || email.isEmpty()) {
            return false;
        }
        return Pattern.matches(EMAIL_PATTERN, email);
    }

    public static boolean isNotEmpty(String text) {
        return text != null && !text.trim().isEmpty();
    }
}
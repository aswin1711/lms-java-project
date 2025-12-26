package com.airtribe.learntrack.util;

public class InputValidator {
    
    public static boolean isValidEmail(String email) {
        return email != null && email.contains("@") && email.contains(".");
    }
    
    public static boolean isValidName(String name) {
        return name != null && !name.trim().isEmpty() && name.length() >= 2;
    }
    
    public static boolean isValidDuration(int duration) {
        return duration > 0 && duration <= 52;
    }
}
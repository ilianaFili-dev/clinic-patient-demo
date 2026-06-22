package com.iliana.clinicpatientdemo.util;

import java.util.Locale;
import java.util.ResourceBundle;

public class LanguageManager {

    private static ResourceBundle bundle;
    private static boolean isGreek = false;

    static {
        bundle = ResourceBundle.getBundle("messages", Locale.ENGLISH);
    }

    public static String get(String key) {
        return bundle.getString(key);
    }

    public static void toggleLanguage() {
        isGreek = !isGreek;
        if (isGreek) {
            bundle = ResourceBundle.getBundle("messages", Locale.forLanguageTag("el"));
        } else {
            bundle = ResourceBundle.getBundle("messages", Locale.ENGLISH);
        }
    }

    public static boolean isGreek() {
        return isGreek;
    }
}
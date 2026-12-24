package com.travelqa.core;

import java.io.InputStream;
import java.util.Properties;

public final class Config {
    private static final Properties VALUES = new Properties();

    static {
        try (InputStream in = Config.class.getResourceAsStream("/framework.properties")) {
            if (in == null) throw new IllegalStateException("Missing framework.properties");
            VALUES.load(in);
        } catch (Exception e) {
            throw new ExceptionInInitializerError(e);
        }
    }

    private Config() {}

    public static String get(String key) {
        return System.getProperty(key, VALUES.getProperty(key, ""));
    }

    public static boolean flag(String key) {
        return Boolean.parseBoolean(get(key));
    }

    public static int number(String key) {
        return Integer.parseInt(get(key));
    }
}

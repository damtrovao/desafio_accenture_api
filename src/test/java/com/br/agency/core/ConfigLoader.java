package com.br.agency.core;

import java.io.InputStream;
import java.util.Properties;

public class ConfigLoader {
    private static final Properties PROPS = new Properties();

    static {
        String env = System.getProperty("test.env");
        if (env == null || env.isBlank()) {
            env = System.getenv("TEST_ENV");
        }
        if (env == null || env.isBlank()) {
            env = "local";
        }
        String path = String.format("/config/%s.properties", env);

        try (InputStream is = ConfigLoader.class.getResourceAsStream(path)) {
            if (is == null) throw new IllegalStateException("Arquivo de config não encontrado: " + path);
            PROPS.load(is);
        } catch (Exception e) {
            throw new RuntimeException("Falha ao carregar config: " + e.getMessage(), e);
        }
    }

    public static String get(String key) {
        String v = PROPS.getProperty(key);
        if (v == null) throw new IllegalArgumentException("Chave de config ausente: " + key);
        return v.trim();
    }
}

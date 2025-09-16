package com.br.agency.core;

public class Config {
    public static String baseUrl() { return ConfigLoader.get("base.url"); }
    public static int timeoutMs() { return Integer.parseInt(ConfigLoader.get("api.timeout.ms")); }
}

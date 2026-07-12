package com.ust.sdet.gate6.shopkart.config;


public class UiConfig {

    private UiConfig(){
    }

    public static String baseUrl(){
        return System.getProperty("baseUrl", EnvConfig.required("SHOPKART_URL")).replaceAll("/$", "");
    }

    public static boolean headless(){
        return Boolean.parseBoolean(System.getProperty("headless", "false"));
    }

    public static boolean headed(){
        return Boolean.parseBoolean(System.getProperty("headless", "false"));
    }
}

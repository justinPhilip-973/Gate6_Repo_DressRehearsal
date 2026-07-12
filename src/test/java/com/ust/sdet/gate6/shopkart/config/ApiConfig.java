package com.ust.sdet.gate6.shopkart.config;

public class ApiConfig {
    private ApiConfig(){
    }

    public static String baseUrl(){
        return System.getProperty("baseUrl", EnvConfig.required("SHOPKART_API_URL")).replaceAll("/$", "");
    }
}

package com.ust.sdet.gate6.shopkart.config;

import io.github.cdimascio.dotenv.Dotenv;

public class EnvConfig {
    private EnvConfig(){  }

    private static final Dotenv dotenv =
            Dotenv.configure()
                    .ignoreIfMissing()
                    .load();

    private static String optional(String value, String backup_val){
        String isval= System.getProperty(value);
        if( isval!=null && !isval.isBlank()){
            return isval;
        }
        String envValue=dotenv.get(value);
        if( envValue!=null && !envValue.isBlank()){
            return envValue;
        }
        return backup_val;
    }

    public static String required(String value){
        String val=optional(value, null);
        if(val==null || val.isBlank()){
            throw new IllegalStateException("Missing required environment variable or system property: " + value);
        }
        return val;
    }
}

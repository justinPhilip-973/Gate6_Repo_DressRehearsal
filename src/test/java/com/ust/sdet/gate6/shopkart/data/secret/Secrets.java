package com.ust.sdet.gate6.shopkart.data.secret;

import com.ust.sdet.gate6.shopkart.config.EnvConfig;

public final class Secrets {

    private Secrets() {
    }

    public static String alicePassword() {
        return EnvConfig.required("SHOPKART_ALICE_PASSWORD");
    }

    public static String bobPassword() {
        return EnvConfig.required("SHOPKART_BOB_PASSWORD");
    }

    public static String carolPassword() {
        return EnvConfig.required("SHOPKART_CAROL_PASSWORD");
    }

}
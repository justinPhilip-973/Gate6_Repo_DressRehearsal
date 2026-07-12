package com.ust.sdet.gate6.shopkart.support;

import com.ust.sdet.gate6.shopkart.ui.components.Header;
import com.ust.sdet.gate6.shopkart.ui.pages.*;
import org.gradle.internal.impldep.com.amazonaws.Response;

public class WorldContext {
    public Response response;
    public int expectedTotal;

    public LoginPage loginPage;
    public ProductListingPage catalogPage;
    public ProductDetailsPage productPage;
    public CartPage cartPage;
    public CheckoutPage checkoutPage;
    public OrderViewingPage orderPage;

    public Header header(){
        return new Header();
    }
}

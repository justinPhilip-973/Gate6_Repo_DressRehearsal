package com.ust.sdet.gate6.shopkart.ui.pages;

import static com.ust.sdet.gate6.shopkart.ui.locators.XPathLocator.*;

public class CheckoutPage extends BasePage {

    public boolean isDisplayed() {
        return isDisplayed(CHECKOUT_FORM);
    }

    public String heading() {
        return text(CHECKOUT_HEADING);
    }

    public CheckoutPage enterDeliveryAddress(String address) {
        typeContent(DELIVERY_ADDRESS, address);
        return this;
    }

    public OrderViewingPage placeOrder() {
        click(PLACE_ORDER_BUTTON);
        return new OrderViewingPage();
    }
}
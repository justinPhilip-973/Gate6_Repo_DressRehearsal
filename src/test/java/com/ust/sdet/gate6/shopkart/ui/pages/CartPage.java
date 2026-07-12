package com.ust.sdet.gate6.shopkart.ui.pages;

import static com.ust.sdet.gate6.shopkart.ui.locators.XPathLocator.*;

public class CartPage extends BasePage {

    public String product(String productName) {
        return text(cartProduct(productName));
    }

    public String sku(String productName) {
        return text(cartSku(productName));
    }

    public int quantity(String productName) {
        return Integer.parseInt(text(cartQuantity(productName)));
    }

    public String lineTotal(String productName) {
        return text(cartLineTotal(productName));
    }

    public String total() {
        return text(CART_TOTAL);
    }

    public boolean contains(String productName) {
        return isDisplayed(cartLine(productName));
    }

    public ProductListingPage continueShopping() {
        click(CONTINUE_SHOPPING_BUTTON);
        return new ProductListingPage();
    }

    public CheckoutPage checkout() {
        click(CHECKOUT_BUTTON);
        return new CheckoutPage();
    }
}
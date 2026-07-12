package com.ust.sdet.gate6.shopkart.ui.pages;

import static com.ust.sdet.gate6.shopkart.ui.locators.XPathLocator.*;

public class ProductDetailsPage extends BasePage {

    public String name() {
        return text(PRODUCT_TITLE);
    }

    public String description() {
        return text(PRODUCT_DESCRIPTION);
    }

    public String category() {
        return text(PRODUCT_CATEGORY);
    }

    public String sku() {
        return text(PRODUCT_SKU);
    }

    public String price() {
        return text(PRODUCT_PRICE);
    }

    public int quantity() {
        return Integer.parseInt(attribute(PRODUCT_QUANTITY, "value"));
    }

    public ProductDetailsPage quantity(int qty) {
        typeContent(PRODUCT_QUANTITY, String.valueOf(qty));
        return this;
    }

    public void addToCart() {
        click(ADD_TO_CART);
    }

    public ProductListingPage backToCatalog() {
        click(BACK_TO_CATALOG);
        return new ProductListingPage();
    }
}
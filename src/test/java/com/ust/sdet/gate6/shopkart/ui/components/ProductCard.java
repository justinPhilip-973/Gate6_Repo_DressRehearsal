package com.ust.sdet.gate6.shopkart.ui.components;

import com.ust.sdet.gate6.shopkart.ui.pages.BasePage;
import com.ust.sdet.gate6.shopkart.ui.pages.LoginPage;
import com.ust.sdet.gate6.shopkart.ui.pages.ProductDetailsPage;

import static com.ust.sdet.gate6.shopkart.ui.locators.XPathLocator.*;

public class ProductCard extends BasePage {

    private final String productName;

    public ProductCard(String productName) {
        this.productName = productName;
    }

    public String name() {
        return text(productTitle(productName));
    }

    public String description() {
        return text(productDescription(productName));
    }

    public String category() {
        return text(productCategory(productName));
    }

    public String sku() {
        return text(productSku(productName));
    }

    public String price() {
        return text(productPrice(productName));
    }

    public String stock() {
        return text(productStock(productName));
    }

    public ProductDetailsPage openByImage() {
        click(productImage(productName));
        return new ProductDetailsPage();
    }

    public ProductDetailsPage openByTitle() {
        click(productTitle(productName));
        return new ProductDetailsPage();
    }

    public ProductCard addToCart(){
        click(addToCartButton(productName));
        return this;
    }

    public boolean isVisible() {
        return isDisplayed(productCard(productName));
    }

}
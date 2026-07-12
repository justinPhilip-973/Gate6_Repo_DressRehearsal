package com.ust.sdet.gate6.shopkart.ui.pages;

import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.WebDriverRunner;
import com.ust.sdet.gate6.shopkart.config.UiConfig;
import com.ust.sdet.gate6.shopkart.ui.components.Header;
import com.ust.sdet.gate6.shopkart.ui.components.ProductCard;


import static com.ust.sdet.gate6.shopkart.ui.locators.XPathLocator.*;

public class ProductListingPage extends BasePage{

    private final Header header = new Header();

    public Header header() {
        return header;
    }

    public ProductListingPage open() {
        Selenide.open(UiConfig.baseUrl());
        return this;
    }

    public String isThisHome() {
        return WebDriverRunner.url();
    }

    public ProductListingPage searchFor(String query){
        typeContent(SEARCH_BOX, query);
        click(SEARCH_BUTTON);
        return this;
    }

    public ProductCard product(String keyword) {
        return new ProductCard(keyword);
    }

    public String currentUrl() {
        return WebDriverRunner.url();
    }




}
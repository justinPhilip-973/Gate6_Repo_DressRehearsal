package com.ust.sdet.gate6.shopkart.ui.components;

import com.ust.sdet.gate6.shopkart.ui.pages.BasePage;
import com.ust.sdet.gate6.shopkart.ui.pages.LoginPage;
import com.ust.sdet.gate6.shopkart.ui.pages.ProductListingPage;

import static com.codeborne.selenide.Condition.visible;
import static com.ust.sdet.gate6.shopkart.ui.locators.XPathLocator.*;

public class Header extends BasePage {

    public ProductListingPage openCatalog() {
        click(CATALOG_BUTTON);
        return new ProductListingPage();
    }

    public void openCart() {
        click(CART_BUTTON);
    }

    public void openApiDocs() {
        click(API_DOCS_BUTTON);
    }

    public LoginPage clickSignIn() {
        click(SIGN_IN_BUTTON);
        return new LoginPage();
    }

    public void signOut() {
        click(SIGN_OUT_BUTTON);
    }

    public void verifyUser(String username) {
        userTag(username).shouldBe(visible);
    }

    public boolean isGuest() {
        return SIGN_IN_BUTTON.exists();
    }

    public boolean isLoggedIn() {
        return CART_BUTTON.exists();
    }

}

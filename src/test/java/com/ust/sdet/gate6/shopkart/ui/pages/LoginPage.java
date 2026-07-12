package com.ust.sdet.gate6.shopkart.ui.pages;

import static com.ust.sdet.gate6.shopkart.ui.locators.XPathLocator.*;

public class LoginPage extends BasePage {

    public LoginPage enterEmail(String email) {
        typeContent(EMAIL_FIELD, email);
        return this;
    }

    public LoginPage enterPassword(String password) {
        typeContent(PASSWORD_FIELD, password);
        return this;
    }

    public void signIn() {
        click(LOGIN_BUTTON);
    }

    public LoginPage  login(String email, String password) {
        enterEmail(email);
        enterPassword(password);
        signIn();
        return this;
    }

    public String errorMessage() {
        return text(LOGIN_ERROR);
    }

    public boolean isDisplayed() {
        return isDisplayed(EMAIL_FIELD);
    }

}
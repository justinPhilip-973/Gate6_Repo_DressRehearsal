package com.ust.sdet.gate6.shopkart.ui.pages;

import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.SelenideElement;

import static com.codeborne.selenide.Condition.visible;

public abstract class BasePage {

    protected BasePage() {
    }

    protected ElementsCollection visibleElements(ElementsCollection elements) {
        return elements.filter(visible);
    }

    protected ElementsCollection elements(ElementsCollection elements) {
        return elements;
    }

    protected void click(SelenideElement element) {
        element.shouldBe(visible).click();
    }

    protected void typeContent(SelenideElement element, CharSequence... text) {
        element.setValue(String.join("", text));
    }

    protected void check(SelenideElement element) {
        if (!element.isSelected()) {
            element.click();
        }
    }

    protected String text(SelenideElement element) {
        return element.getText();
    }

    protected boolean isDisplayed(SelenideElement element) {
        return element.isDisplayed();
    }

    protected boolean isEnabled(SelenideElement element) {
        return element.isEnabled();
    }

    protected String attribute(SelenideElement element, String name) {
        return element.getAttribute(name);
    }


}


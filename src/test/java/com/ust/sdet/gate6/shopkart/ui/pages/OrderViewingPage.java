package com.ust.sdet.gate6.shopkart.ui.pages;

import static com.ust.sdet.gate6.shopkart.ui.locators.XPathLocator.*;

public class OrderViewingPage extends BasePage {


    public boolean isDisplayed() {
        return isDisplayed(ORDER_CONFIRMATION_SECTION);
    }

    public String heading() {
        return text(ORDER_CONFIRMATION_HEADING);
    }

    public String orderNumber() {
        return text(ORDER_NUMBER);
    }

    public String orderId() {
        return orderNumber()
                .replace("Order #", "")
                .trim();
    }

    public String status() {
        return text(ORDER_STATUS);
    }

    public String total() {
        return text(ORDER_TOTAL);
    }

    public String deliveryAddress() {
        return text(DELIVERY_ADDRESS);
    }

    public boolean hasStatus(String expectedStatus) {
        return status().equalsIgnoreCase(expectedStatus);
    }

    public boolean hasTotal(String expectedTotal) {
        return total().equals(expectedTotal);
    }

    public ProductListingPage returnToCatalog() {
        click(RETURN_TO_CATALOG_BUTTON);
        return new ProductListingPage();
    }

}
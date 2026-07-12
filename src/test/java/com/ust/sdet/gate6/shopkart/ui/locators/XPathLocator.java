package com.ust.sdet.gate6.shopkart.ui.locators;

import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.SelenideElement;

import static com.codeborne.selenide.Selenide.$$x;
import static com.codeborne.selenide.Selenide.$x;

public final class XPathLocator {

    private XPathLocator(){
    }

    //    COMMON HEADERS ANY USER CAN SEE
    public static final SelenideElement SHOPKART_LOGO =
            $x("//button[contains(@class,'brand')]");

    public static final SelenideElement CATALOG_BUTTON =
            $x("//button[normalize-space()='Catalog']");


    //    HEADER ONLY GUEST USER CAN SEE
    public static final SelenideElement SIGN_IN_BUTTON =
            $x("//button[normalize-space()='Sign in']");


    //    HEADERS ONLY AUTHENTICATED USER CAN SEE

    public static final SelenideElement CART_BUTTON =
            $x("//button[normalize-space()='Cart']");

    public static final SelenideElement API_DOCS_BUTTON =
            $x("//a[normalize-space()='API docs']");

    public static final SelenideElement SIGN_OUT_BUTTON =
            $x("//button[@aria-label='Sign out']");

    public static SelenideElement userTag(String username) {
        return $x(String.format(
                "//span[contains(@class,'signed-in') and normalize-space()='%s']",
                username
        ));
    }


    // SEARCH SECTION
    public static final SelenideElement SEARCH_BOX =
            $x("//input[@id='catalog-search']");

    public static final SelenideElement SEARCH_BUTTON =
            $x("//button[@type='submit' and normalize-space()='Search']");


    // PRODUCT CARD CONTENTS
    // ALL PRODUCT CARDS
    public static final ElementsCollection PRODUCT_CARDS =
            $$x("//div[contains(@class,'product-card')]");


    private static final String PRODUCT_CARD =
            "//div[contains(@class,'product-card')]" +
                    "[.//h2/button[contains(" +
                    "translate(normalize-space(.)," +
                    "'ABCDEFGHIJKLMNOPQRSTUVWXYZ'," +
                    "'abcdefghijklmnopqrstuvwxyz')," +
                    "'%s')]]";

    public static SelenideElement productCard(String keyword) {
        return $x(String.format(PRODUCT_CARD, keyword.toLowerCase()));
    }

    // IMAGE
    public static SelenideElement productImage(String keyword) {
        return productCard(keyword)
                .$x(".//button[contains(@class,'product-image')]");
    }

    // TITLE BUTTON
    public static SelenideElement productTitle(String keyword) {
        return productCard(keyword)
                .$x(".//h2/button");
    }

    // CATEGORY
    public static SelenideElement productCategory(String keyword) {
        return productCard(keyword)
                .$x(".//div[contains(@class,'product-meta')]/span[1]");
    }

    // SKU
    public static SelenideElement productSku(String keyword) {
        return productCard(keyword)
                .$x(".//div[contains(@class,'product-meta')]/span[2]");
    }

    // DESCRIPTION
    public static SelenideElement productDescription(String keyword) {
        return productCard(keyword)
                .$x(".//p");
    }

    // PRICE
    public static SelenideElement productPrice(String keyword) {
        return productCard(keyword)
                .$x(".//strong");
    }

    // STOCK
    public static SelenideElement productStock(String keyword) {
        return productCard(keyword)
                .$x(".//span[contains(@class,'stock')]");
    }

    // ADD TO CART
    public static SelenideElement addToCartButton(String keyword) {
        return productCard(keyword)
                .$x(".//button[contains(@class,'quick-add')]");
    }


    // PRODUCT DETAILS PAGE

    public static final SelenideElement BACK_TO_CATALOG =
            $x("//button[contains(@class,'back-button')]");

    public static final SelenideElement PRODUCT_DETAIL_IMAGE =
            $x("//section[contains(@class,'product-detail')]//div[contains(@class,'detail-image')]");

    public static final SelenideElement PRODUCT_CATEGORY =
            $x("//section[contains(@class,'product-detail')]//span[contains(@class,'category-label')]");

    public static final SelenideElement PRODUCT_TITLE =
            $x("//section[contains(@class,'product-detail')]//h1");

    public static final SelenideElement PRODUCT_SKU =
            $x("//section[contains(@class,'product-detail')]//p[contains(@class,'sku')]");

    public static final SelenideElement PRODUCT_DESCRIPTION =
            $x("//section[contains(@class,'product-detail')]//p[not(contains(@class,'sku'))]");

    public static final SelenideElement PRODUCT_PRICE =
            $x("//section[contains(@class,'product-detail')]//strong[contains(@class,'detail-price')]");

    public static final SelenideElement PRODUCT_QUANTITY =
            $x("//input[@id='quantity']");

    public static final SelenideElement ADD_TO_CART =
            $x("//button[contains(@class,'primary-button')]");



    // LOGIN PAGE

    public static final SelenideElement EMAIL_FIELD =
            $x("//input[@id='email']");

    public static final SelenideElement PASSWORD_FIELD =
            $x("//input[@id='password']");

    public static final SelenideElement LOGIN_BUTTON =
            $x("//form[contains(@class,'auth-form')]//button[@type='submit']");

    public static final SelenideElement LOGIN_ERROR =
            $x("//div[contains(@class,'alert') and contains(@class,'error')]");



    // CART PAGE

    public static final ElementsCollection CART_LINES =
            $$x("//tr[contains(@class,'cart-line')]");

    public static final SelenideElement CART_TOTAL =
            $x("//strong[@data-role='cart-total']");

    public static final SelenideElement CONTINUE_SHOPPING_BUTTON =
            $x("//button[normalize-space()='Continue shopping']");

    public static final SelenideElement CHECKOUT_BUTTON =
            $x("//button[contains(@class,'primary-button') and normalize-space()='Checkout']");

    private static final String CART_LINE =
            "//tr[contains(@class,'cart-line')][td[1][contains(normalize-space(.),'%s')]]";

    public static SelenideElement cartLine(String productName) {
        return $x(String.format(CART_LINE, productName));
    }

    public static SelenideElement cartProduct(String productName) {
        return cartLine(productName).$x("./td[1]");
    }

    public static SelenideElement cartSku(String productName) {
        return cartLine(productName).$x("./td[2]");
    }

    public static SelenideElement cartQuantity(String productName) {
        return cartLine(productName).$x("./td[3]");
    }

    public static SelenideElement cartLineTotal(String productName) {
        return cartLine(productName).$x("./td[4]");
    }


    // CHECKOUT PAGE

    public static final SelenideElement DELIVERY_ADDRESS =
            $x("//textarea[@id='address']");

    public static final SelenideElement PLACE_ORDER_BUTTON =
            $x("//button[@type='submit' and normalize-space()='Place order']");

    public static final SelenideElement CHECKOUT_HEADING =
            $x("//h1[normalize-space()='Checkout']");

    public static final SelenideElement CHECKOUT_FORM =
            $x("//form[contains(@class,'checkout-form')]");



// ORDER CONFIRMATION PAGE

    public static final SelenideElement ORDER_CONFIRMATION_SECTION =
            $x("//section[contains(@class,'order-confirmation')]");


    public static final SelenideElement ORDER_CONFIRMATION_HEADING =
            $x("//section[contains(@class,'order-confirmation')]//h1");


    public static final SelenideElement ORDER_NUMBER =
            $x("//section[contains(@class,'order-confirmation')]//p[contains(normalize-space(),'Order #')]");


    public static final SelenideElement ORDER_STATUS =
            $x("//*[@data-field='order-status']");


    public static final SelenideElement ORDER_TOTAL =
            $x("//*[@data-field='order-total']");


    public static final SelenideElement ORDER_DELIVERY_ADDRESS =
            $x("//section[contains(@class,'order-confirmation')]//dt[normalize-space()='Delivery address']/following-sibling::dd");


    public static final SelenideElement RETURN_TO_CATALOG_BUTTON =
            $x("//button[normalize-space()='Return to catalog']");



}


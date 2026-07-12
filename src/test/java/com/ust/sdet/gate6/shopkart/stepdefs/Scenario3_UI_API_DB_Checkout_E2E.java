package com.ust.sdet.gate6.shopkart.stepdefs;

import com.ust.sdet.gate6.shopkart.data.secret.Secrets;
import com.ust.sdet.gate6.shopkart.support.WorldContext;
import com.ust.sdet.gate6.shopkart.ui.pages.*;
import io.cucumber.java.en.*;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class Scenario3_UI_API_DB_Checkout_E2E {
    private final WorldContext world;

    public Scenario3_UI_API_DB_Checkout_E2E(WorldContext world){
        this.world = world;
    }

    @Given("{string} is logged in")
    public void userIsLoggedIn(String user){

        world.catalogPage = new ProductListingPage().open();

        world.loginPage = world.catalogPage.header().clickSignIn();

        switch(user.toLowerCase()){
            case "alice" ->
                    world.loginPage.login( "alice@shopkart.test", Secrets.alicePassword());

            case "bob" ->
                    world.loginPage.login("bob@shopkart.test", Secrets.bobPassword());

            case "carol" ->
                    world.loginPage.login("carol@shopkart.test", Secrets.carolPassword());

            default ->
                    throw new IllegalArgumentException("Unknown user " + user);
        }
    }


    @Given("she adds {int} x {string} to her cart")
    public void addProduct(int quantity, String product){
        world.catalogPage = new ProductListingPage();

        world.productPage =
                world.catalogPage
                        .searchFor(product)
                        .product(product)
                        .openByTitle();

        world.productPage.quantity(quantity).addToCart();

    }

    @When("she checks out with a valid address")
    public void checkout(){
        world.cartPage =
                new CartPage();

        world.checkoutPage = world.cartPage.checkout();

        world.orderPage = world.checkoutPage
                            .enterDeliveryAddress("UST Campus Techno Park")
                            .placeOrder();

    }


    @Then("the order confirmation shows status {string}")
    public void verifyStatus(String status){
        assertEquals(status, world.orderPage.status());

    }

}

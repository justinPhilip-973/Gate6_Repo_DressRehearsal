package com.ust.sdet.gate6.shopkart.stepdefs;

import com.ust.sdet.gate6.shopkart.support.WorldContext;
import com.ust.sdet.gate6.shopkart.ui.components.ProductCard;
import com.ust.sdet.gate6.shopkart.ui.pages.ProductListingPage;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class Scenario1_UI_API_ProductSteps {

    private final WorldContext world;

    public Scenario1_UI_API_ProductSteps(WorldContext world){
        this.world = world;
    }

    @Given("the catalog is open")
    public void theCatalogIsOpen(){
        world.catalogPage = new ProductListingPage().open();

    }

    @When("I search for {string}")
    public void iSearchFor(String query){
        world.catalogPage.searchFor(query);
    }

    @Then("I see relevant {string} products displayed")
    public void iSeeRelevantProductsDisplayed(String query){
        ProductCard card = world.catalogPage.product(query);

        assertTrue(card.isVisible());

        assertTrue(card.name().toLowerCase().contains(query.toLowerCase()));
        assertTrue(card.description().toLowerCase().contains(query.toLowerCase()));

    }

}

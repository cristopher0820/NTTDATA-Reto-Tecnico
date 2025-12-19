package com.exercise.saucedemo.pages;

import net.thucydides.core.pages.PageObject;
import net.thucydides.core.annotations.findby.FindBy;
import net.thucydides.core.pages.WebElementFacade;

public class InventoryPage extends PageObject {

    @FindBy(id = "add-to-cart-sauce-labs-backpack")
    private WebElementFacade addBackpackButton;

    @FindBy(id = "add-to-cart-sauce-labs-bike-light")
    private WebElementFacade addBikeLightButton;

    @FindBy(className = "shopping_cart_link")
    private WebElementFacade cartLink;

    public void addTwoProductsToCart() {
        addBackpackButton.click();
        addBikeLightButton.click();
    }

    public void goToCart() {
        cartLink.click();
    }
}

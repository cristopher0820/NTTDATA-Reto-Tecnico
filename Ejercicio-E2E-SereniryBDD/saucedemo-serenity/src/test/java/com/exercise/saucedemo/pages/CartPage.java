package com.exercise.saucedemo.pages;

import net.thucydides.core.pages.PageObject;
import net.thucydides.core.annotations.findby.FindBy;
import net.thucydides.core.pages.WebElementFacade;

public class CartPage extends PageObject {

    @FindBy(id = "checkout")
    private WebElementFacade checkoutButton;

    public void goToCheckout() {
        checkoutButton.click();
    }
}

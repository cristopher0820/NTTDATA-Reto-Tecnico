package com.exercise.saucedemo.steps;

import com.exercise.saucedemo.pages.CartPage;
import com.exercise.saucedemo.pages.CheckoutPage;
import com.exercise.saucedemo.pages.InventoryPage;
import com.exercise.saucedemo.pages.LoginPage;

import net.thucydides.core.annotations.Step;
import net.thucydides.core.annotations.Steps;

import static org.assertj.core.api.Assertions.assertThat;

public class PurchaseSteps {

    @Steps
    LoginPage loginPage;

    @Steps
    InventoryPage inventoryPage;

    @Steps
    CartPage cartPage;

    @Steps
    CheckoutPage checkoutPage;

    @Step("User logs in with valid credentials")
    public void loginWithStandardUser() {
        loginPage.open();
        loginPage.loginAs("standard_user", "secret_sauce");
    }

    @Step("User adds products to the cart")
    public void addProductsToCart() {
        inventoryPage.addTwoProductsToCart();
        inventoryPage.goToCart();
    }

    @Step("User completes checkout information")
    public void completeCheckoutForm() {
        cartPage.goToCheckout();
        checkoutPage.fillCustomerInformation("Cristopher", "Cardenas", "170000");
    }

    @Step("User finishes purchase and verifies confirmation")
    public void finishPurchaseAndVerify() {
        checkoutPage.finishOrder();
        assertThat(checkoutPage.confirmationMessage())
                .isEqualTo("THANK YOU FOR YOUR ORDER");
    }
}

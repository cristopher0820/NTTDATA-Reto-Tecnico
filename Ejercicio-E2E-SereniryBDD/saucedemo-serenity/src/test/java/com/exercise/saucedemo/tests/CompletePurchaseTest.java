package com.exercise.saucedemo.tests;

import com.exercise.saucedemo.steps.PurchaseSteps;

import net.thucydides.core.annotations.Steps;
import net.thucydides.junit.runners.ThucydidesRunner;

import org.junit.Test;
import org.junit.runner.RunWith;

@RunWith(ThucydidesRunner.class)
public class CompletePurchaseTest {

    @Steps
    PurchaseSteps purchaseSteps;

    @Test
    public void user_can_complete_a_purchase_flow() {
        purchaseSteps.loginWithStandardUser();
        purchaseSteps.addProductsToCart();
        purchaseSteps.completeCheckoutForm();
        purchaseSteps.finishPurchaseAndVerify();
    }
}

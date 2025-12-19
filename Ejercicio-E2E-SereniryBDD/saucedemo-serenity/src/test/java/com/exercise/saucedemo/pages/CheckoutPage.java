package com.exercise.saucedemo.pages;

import net.thucydides.core.pages.PageObject;
import net.thucydides.core.annotations.findby.FindBy;
import net.thucydides.core.pages.WebElementFacade;

public class CheckoutPage extends PageObject {

    @FindBy(id = "first-name")
    private WebElementFacade firstName;

    @FindBy(id = "last-name")
    private WebElementFacade lastName;

    @FindBy(id = "postal-code")
    private WebElementFacade postalCode;

    @FindBy(id = "continue")
    private WebElementFacade continueButton;

    @FindBy(id = "finish")
    private WebElementFacade finishButton;

    @FindBy(className = "complete-header")
    private WebElementFacade completeHeader;

    public void fillCustomerInformation(String fName, String lName, String zip) {
        firstName.type(fName);
        lastName.type(lName);
        postalCode.type(zip);
        continueButton.click();
    }

    public void finishOrder() {
        finishButton.click();
    }

    public String confirmationMessage() {
        return completeHeader.getText();
    }
}

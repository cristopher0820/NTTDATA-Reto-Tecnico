package com.exercise.saucedemo.pages;

import net.thucydides.core.annotations.DefaultUrl;
import net.thucydides.core.pages.PageObject;

@DefaultUrl("https://www.saucedemo.com/")
public class LoginPage extends PageObject {

    public void loginAs(String username, String password) {
        $("#user-name").type(username);
        $("#password").type(password);
        $("#login-button").click();
    }
}

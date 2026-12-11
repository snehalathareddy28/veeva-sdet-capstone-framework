package com.veeva.ui.pages;

import org.openqa.selenium.By;

public class LoginPage extends BasePage {
    private final By usernameInput = By.name("username");
    private final By passwordInput = By.name("password");
    private final By loginButton = By.cssSelector("button[type='submit']");
    private final By errorBanner = By.cssSelector(".oxd-alert-content-text");

    public LoginPage(int timeoutSeconds) {
        super(timeoutSeconds);
    }

    public void login(String username, String password) {
        type(usernameInput, username);
        type(passwordInput, password);
        click(loginButton);
    }

    public String getErrorMessage() {
        return getText(errorBanner);
    }
}

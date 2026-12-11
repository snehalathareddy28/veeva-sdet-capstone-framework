package com.veeva.ui.pages;

import org.openqa.selenium.By;

public class DashboardPage extends BasePage {
    private final By dashboardHeader = By.cssSelector(".oxd-topbar-header-breadcrumb h6");
    private final By userDropdown = By.cssSelector(".oxd-userdropdown-tab");

    public DashboardPage(int timeoutSeconds) {
        super(timeoutSeconds);
    }

    public String getHeaderTitle() {
        return getText(dashboardHeader);
    }

    public boolean isUserMenuDisplayed() {
        return waitForVisible(userDropdown).isDisplayed();
    }
}

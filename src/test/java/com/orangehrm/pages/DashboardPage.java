package com.orangehrm.pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.util.List;
import java.util.stream.Collectors;

public class DashboardPage extends BasePage {
    private static final By HEADER = By.cssSelector("h6.oxd-topbar-header-breadcrumb-module");
    private static final By MENU_ITEMS = By.cssSelector("span.oxd-main-menu-item--name");

    @Step("Read the dashboard header")
    public String getHeaderText() {
        wait.until(ExpectedConditions.textToBe(HEADER, "Dashboard"));
        return textOf(HEADER);
    }

    @Step("Read all sidebar menu items")
    public List<String> getSidebarItems() {
        wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(MENU_ITEMS));
        return driver.findElements(MENU_ITEMS).stream()
                .map(e -> e.getText().trim())
                .collect(Collectors.toList());
    }

    public PimPage goToPim() {
        openSidebar("PIM");
        return new PimPage();
    }

    public AdminPage goToAdmin() {
        openSidebar("Admin");
        return new AdminPage();
    }
}

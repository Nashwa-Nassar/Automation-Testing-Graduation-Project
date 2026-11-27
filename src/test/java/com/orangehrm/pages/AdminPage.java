package com.orangehrm.pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;

public class AdminPage extends BasePage {
    private static final By ADD_BTN = By.xpath("//button[normalize-space()='Add']");

    @Step("Wait for Admin > User Management > Users")
    public AdminPage waitForUsersPage() {
        waitForUrlContains("/admin/viewSystemUsers");
        return this;
    }

    @Step("Click Add")
    public AdminPage clickAdd() {
        click(ADD_BTN);
        waitForUrlContains("/admin/saveSystemUser");
        return this;
    }

    @Step("Check field is displayed: {0}")
    public boolean isFieldDisplayed(String label) {
        return isDisplayed(By.xpath("//label[normalize-space()='" + label + "']"));
    }
}

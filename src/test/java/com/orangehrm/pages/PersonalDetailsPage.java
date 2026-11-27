package com.orangehrm.pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;

public class PersonalDetailsPage extends BasePage {
    private static final By HEADER = By.xpath("//h6[normalize-space()='Personal Details']");
    private static final By FIRST_NAME = By.name("firstName");
    private static final By LAST_NAME = By.name("lastName");

    @Step("Check Personal Details header is displayed")
    public boolean isHeaderDisplayed() {
        return isDisplayed(HEADER);
    }

    @Step("Read saved first name")
    public String getFirstName() {
        return valueWhenLoaded(FIRST_NAME);
    }

    @Step("Read saved last name")
    public String getLastName() {
        return valueWhenLoaded(LAST_NAME);
    }

    // The form is populated asynchronously, so wait for a non-empty value.
    private String valueWhenLoaded(By locator) {
        return wait.until(d -> {
            String v = d.findElement(locator).getAttribute("value");
            return (v == null || v.isEmpty()) ? null : v;
        });
    }

    public PimPage backToEmployeeList() {
        return new PimPage().openEmployeeList();
    }
}

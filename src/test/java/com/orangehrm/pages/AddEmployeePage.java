package com.orangehrm.pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;

public class AddEmployeePage extends BasePage {
    private static final By FIRST_NAME = By.name("firstName");
    private static final By LAST_NAME = By.name("lastName");
    private static final By SAVE_BTN = By.xpath("//button[normalize-space()='Save']");
    private static final By FIRST_NAME_ERROR = By.xpath(
            "//input[@name='firstName']/following::span[contains(@class,'oxd-input-field-error-message')][1]");

    @Step("Check First Name field is displayed")
    public boolean isFirstNameDisplayed() {
        return isDisplayed(FIRST_NAME);
    }

    @Step("Check Last Name field is displayed")
    public boolean isLastNameDisplayed() {
        return isDisplayed(LAST_NAME);
    }

    @Step("Fill employee name (first: '{0}', last: '{1}')")
    public AddEmployeePage fillName(String first, String last) {
        type(FIRST_NAME, first);
        type(LAST_NAME, last);
        return this;
    }

    @Step("Click Save")
    public void save() {
        click(SAVE_BTN);
    }

    @Step("Read the First Name validation error")
    public String getFirstNameError() {
        return textOf(FIRST_NAME_ERROR);
    }

    @Step("Save and wait for Personal Details")
    public PersonalDetailsPage saveAndOpenPersonalDetails() {
        save();
        waitForUrlContains("/pim/viewPersonalDetails");
        return new PersonalDetailsPage();
    }
}

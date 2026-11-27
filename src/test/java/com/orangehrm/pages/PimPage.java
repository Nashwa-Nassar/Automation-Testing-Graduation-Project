package com.orangehrm.pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;

public class PimPage extends BasePage {
    private static final By EMPLOYEE_LIST_TAB = By.xpath("//a[normalize-space()='Employee List']");
    private static final By ADD_EMPLOYEE_TAB = By.xpath("//a[normalize-space()='Add Employee']");
    private static final By EMPLOYEE_NAME_INPUT = By.xpath(
            "//label[normalize-space()='Employee Name']/ancestor::div[contains(concat(' ', normalize-space(@class), ' '), ' oxd-input-group ')][1]//input");
    private static final By SEARCH_BTN = By.xpath("//button[normalize-space()='Search']");
    private static final By TABLE_BODY = By.cssSelector("div.oxd-table-body");
    private static final By NO_RECORDS = By.xpath("//*[@id=\"app\"]/div[1]/div[2]/div[2]/div/div[2]/div[2]/div/span");

    @Step("Open PIM > Employee List")
    public PimPage openEmployeeList() {
        click(EMPLOYEE_LIST_TAB);
        waitForUrlContains("/pim/viewEmployeeList");
        return this;
    }

    @Step("Open PIM > Add Employee")
    public AddEmployeePage openAddEmployee() {
        click(ADD_EMPLOYEE_TAB);
        waitForUrlContains("/pim/addEmployee");
        return new AddEmployeePage();
    }

    @Step("Search for employee: {0}")
    public PimPage searchEmployee(String name) {
        log.info("Searching employee '{}'", name);
        type(EMPLOYEE_NAME_INPUT, name);
        click(SEARCH_BTN);
        return this;
    }

    /** True once the results table contains every given text fragment. */
    @Step("Check results table contains the searched name")
    public boolean resultsContainAll(String... parts) {
        try {
            return wait.until(d -> {
                String body = d.findElement(TABLE_BODY).getText();
                for (String p : parts) if (!body.contains(p)) return false;
                return true;
            });
        } catch (TimeoutException e) {
            return false;
        }
    }

    @Step("Check 'No Records Found' is displayed")
    public boolean isNoRecordsFoundDisplayed() {
        return isDisplayed(NO_RECORDS);
    }
}

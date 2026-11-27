package com.orangehrm.pages;

import com.orangehrm.utils.ConfigReader;
import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.util.List;
import java.util.stream.Collectors;

public class LoginPage extends BasePage {
    private static final By USERNAME = By.name("username");
    private static final By PASSWORD = By.name("password");
    private static final By LOGIN_BTN = By.cssSelector("button[type='submit']");
    private static final By ERROR_ALERT = By.cssSelector("p.oxd-alert-content-text");
    private static final By FIELD_ERRORS = By.cssSelector("span.oxd-input-field-error-message");
    private static final By FOOTER_TEXT = By.xpath("//p[contains(normalize-space(),'OrangeHRM, Inc')]");
    private static final By COMPANY_LINK = By.xpath("//a[contains(normalize-space(),'OrangeHRM, Inc')]");

    @Step("Open the login page")
    public LoginPage open() {
        log.info("Opening login page");
        driver.get(ConfigReader.get("base.url") + "auth/login");
        visible(USERNAME);
        return this;
    }

    @Step("Enter credentials (username: {0}) and click Login")
    public void login(String username, String password) {
        log.info("Logging in as '{}'", username);
        type(USERNAME, username);
        type(PASSWORD, password);
        click(LOGIN_BTN);
    }

    @Step("Log in as {0} and wait for dashboard")
    public DashboardPage loginAs(String username, String password) {
        login(username, password);
        wait.until(ExpectedConditions.urlContains("/dashboard/index"));
        return new DashboardPage();
    }

    @Step("Read the login error message")
    public String getErrorMessage() {
        return textOf(ERROR_ALERT);
    }

    @Step("Read the 'Required' validation messages")
    public List<String> getRequiredMessages() {
        wait.until(d -> d.findElements(FIELD_ERRORS).size() >= 2);
        return driver.findElements(FIELD_ERRORS).stream()
                .map(e -> e.getText().trim())
                .collect(Collectors.toList());
    }

    @Step("Read the footer text")
    public String getFooterText() {
        WebElement footer = visible(FOOTER_TEXT);
        scrollIntoView(footer);
        return footer.getText();
    }

    @Step("Click the 'OrangeHRM, Inc' link and switch to the new tab")
    public String clickCompanyLinkAndGetNewTabUrl() {
        String parent = driver.getWindowHandle();
        WebElement link = visible(COMPANY_LINK);
        scrollIntoView(link);
        link.click();
        wait.until(ExpectedConditions.numberOfWindowsToBe(2));
        for (String handle : driver.getWindowHandles()) {
            if (!handle.equals(parent)) driver.switchTo().window(handle);
        }
        wait.until(ExpectedConditions.urlContains("orangehrm.com"));
        return driver.getCurrentUrl();
    }
}

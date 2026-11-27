package com.orangehrm.tests;

import com.orangehrm.base.BaseTest;
import com.orangehrm.pages.DashboardPage;
import com.orangehrm.pages.LoginPage;
import com.orangehrm.utils.JsonDataReader;
import io.qameta.allure.Description;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import java.util.List;
import java.util.Map;

@Epic("OrangeHRM")
@Feature("Login")
public class LoginTests extends BaseTest {

    @DataProvider(name = "validLogin")
    public Object[][] validLogin() { return JsonDataReader.provider("validLogin"); }

    @DataProvider(name = "invalidLogin")
    public Object[][] invalidLogin() { return JsonDataReader.provider("invalidLogin"); }

    @Test(dataProvider = "validLogin", description = "TC1 - Login with valid credentials")
    @Description("Valid credentials land on the dashboard")
    public void tc01_validLogin(Map<String, String> data) {
        LoginPage login = new LoginPage().open();
        login.login(data.get("username"), data.get("password"));
        Assert.assertTrue(login.waitForUrlContains("/dashboard/index"),
                "URL should contain /dashboard/index but was " + login.currentUrl());
        Assert.assertEquals(new DashboardPage().getHeaderText(), "Dashboard");
    }

    @Test(dataProvider = "invalidLogin", description = "TC2 - Login with invalid credentials")
    public void tc02_invalidLogin(Map<String, String> data) {
        LoginPage login = new LoginPage().open();
        login.login(data.get("username"), data.get("password"));
        Assert.assertEquals(login.getErrorMessage(), "Invalid credentials");
    }

    @Test(description = "TC3 - Login with empty fields")
    public void tc03_emptyFields() {
        LoginPage login = new LoginPage().open();
        login.login("", "");
        List<String> errors = login.getRequiredMessages();
        Assert.assertEquals(errors.size(), 2, "Expected a validation message under both fields");
        for (String e : errors) Assert.assertEquals(e, "Required");
    }
}

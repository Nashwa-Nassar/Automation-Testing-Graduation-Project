package com.orangehrm.base;

import com.orangehrm.pages.DashboardPage;
import com.orangehrm.pages.LoginPage;
import com.orangehrm.utils.JsonDataReader;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import java.util.Map;

public class BaseTest {

    @BeforeMethod(alwaysRun = true)
    public void setUp() {
        DriverFactory.initDriver();
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown() {
        DriverFactory.quitDriver();
    }

    protected DashboardPage loginAsAdmin() {
        Map<String, String> creds = JsonDataReader.first("validLogin");
        LoginPage login = new LoginPage();
        login.open();
        return login.loginAs(creds.get("username"), creds.get("password"));
    }
}

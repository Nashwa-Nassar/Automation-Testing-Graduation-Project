package com.orangehrm.tests;

import com.orangehrm.base.BaseTest;
import com.orangehrm.pages.LoginPage;
import com.orangehrm.utils.JsonDataReader;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import java.util.List;
import java.util.Map;

@Epic("OrangeHRM")
@Feature("UI")
public class UiTests extends BaseTest {

    @DataProvider(name = "sidebarMenu")
    public Object[][] sidebarMenu() { return JsonDataReader.provider("sidebarMenu"); }

    @Test(description = "TC10 - Verify the OrangeHRM footer/branding link")
    public void tc10_footerBrandingLink() {
        LoginPage login = new LoginPage().open();
        Assert.assertTrue(login.getFooterText().contains("OrangeHRM, Inc"), "Footer should mention OrangeHRM, Inc");
        String newTabUrl = login.clickCompanyLinkAndGetNewTabUrl();
        Assert.assertTrue(newTabUrl.contains("orangehrm.com"), "New tab URL was " + newTabUrl);
    }

    @Test(dataProvider = "sidebarMenu", description = "TC11 - Verify sidebar menu UI")
    public void tc11_sidebarMenu(Map<String, String> data) {
        List<String> actual = loginAsAdmin().getSidebarItems();
        for (String expected : data.get("items").split(",")) {
            Assert.assertTrue(actual.contains(expected.trim()),
                    "Sidebar should contain '" + expected.trim() + "' but has " + actual);
        }
    }
}

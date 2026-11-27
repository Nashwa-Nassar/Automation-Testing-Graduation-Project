package com.orangehrm.tests;

import com.orangehrm.base.BaseTest;
import com.orangehrm.pages.AdminPage;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

@Epic("OrangeHRM")
@Feature("Admin")
public class AdminTests extends BaseTest {

    @Test(description = "TC9 - Verify Admin > Add User page")
    public void tc09_addUserFormFields() {
        AdminPage admin = loginAsAdmin().goToAdmin().waitForUsersPage().clickAdd();
        SoftAssert soft = new SoftAssert();
        for (String field : new String[]{"User Role", "Employee Name", "Username", "Password"}) {
            soft.assertTrue(admin.isFieldDisplayed(field), field + " field should be displayed");
        }
        soft.assertAll();
    }
}

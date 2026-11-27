package com.orangehrm.tests;

import com.orangehrm.base.BaseTest;
import com.orangehrm.pages.AddEmployeePage;
import com.orangehrm.pages.PersonalDetailsPage;
import com.orangehrm.pages.PimPage;
import com.orangehrm.utils.JsonDataReader;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import java.util.Map;
import java.util.UUID;

@Epic("OrangeHRM")
@Feature("PIM")
public class PimTests extends BaseTest {

    @DataProvider(name = "knownEmployee")
    public Object[][] knownEmployee() { return JsonDataReader.provider("knownEmployee"); }

    @DataProvider(name = "unknownEmployee")
    public Object[][] unknownEmployee() { return JsonDataReader.provider("unknownEmployee"); }

    @DataProvider(name = "addEmployeeNegative")
    public Object[][] addEmployeeNegative() { return JsonDataReader.provider("addEmployeeNegative"); }

    @DataProvider(name = "addEmployee")
    public Object[][] addEmployee() { return JsonDataReader.provider("addEmployee"); }

    @Test(dataProvider = "knownEmployee", description = "TC4 - Search for an employee")
    public void tc04_searchExistingEmployee(Map<String, String> data) {
        PimPage pim = loginAsAdmin().goToPim().openEmployeeList();
        pim.searchEmployee(data.get("name"));
        Assert.assertTrue(pim.resultsContainAll(data.get("name")),
                "Results should contain " + data.get("name"));
    }

    @Test(dataProvider = "unknownEmployee", description = "TC5 - Search for a non-existing employee")
    public void tc05_searchNonExistingEmployee(Map<String, String> data) {
        PimPage pim = loginAsAdmin().goToPim().openEmployeeList();
        pim.searchEmployee(data.get("name"));
        Assert.assertTrue(pim.isNoRecordsFoundDisplayed(), "'No Records Found' should be displayed");
    }

    @Test(description = "TC6 - Open Add Employee page")
    public void tc06_openAddEmployeePage() {
        PimPage pim = loginAsAdmin().goToPim();
        AddEmployeePage add = pim.openAddEmployee();
        Assert.assertTrue(add.currentUrl().contains("/pim/addEmployee"), "URL: " + add.currentUrl());
        Assert.assertTrue(add.isFirstNameDisplayed(), "First Name should be displayed");
        Assert.assertTrue(add.isLastNameDisplayed(), "Last Name should be displayed");
    }

    @Test(dataProvider = "addEmployeeNegative", description = "TC7 - Add employee with empty required field")
    public void tc07_addEmployeeWithoutFirstName(Map<String, String> data) {
        AddEmployeePage add = loginAsAdmin().goToPim().openAddEmployee();
        add.fillName("", data.get("lastName"));
        add.save();
        Assert.assertEquals(add.getFirstNameError(), "Required");
    }

    @Test(dataProvider = "addEmployee", description = "TC8 - E2E: add a new employee successfully")
    public void tc08_addEmployeeEndToEnd(Map<String, String> data) {
        String first = data.get("firstName");
        // Unique last name so the later search matches only this run's employee
        String suffix = UUID.randomUUID().toString().replaceAll("[^a-f]", "");
        String last = data.get("lastName") + (suffix + "abcdef").substring(0, 6);

        PimPage pim = loginAsAdmin().goToPim();
        PersonalDetailsPage details = pim.openAddEmployee().fillName(first, last).saveAndOpenPersonalDetails();

        Assert.assertTrue(details.currentUrl().contains("/pim/viewPersonalDetails"), "URL: " + details.currentUrl());
        Assert.assertTrue(details.isHeaderDisplayed(), "Personal Details page should be displayed");
        Assert.assertEquals(details.getFirstName(), first);
        Assert.assertEquals(details.getLastName(), last);

        PimPage list = details.backToEmployeeList();
        list.searchEmployee(first + " " + last);
        Assert.assertTrue(list.resultsContainAll(first, last), "New employee should appear in results");
    }
}

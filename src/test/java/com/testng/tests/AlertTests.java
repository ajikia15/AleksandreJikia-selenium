package com.testng.tests;

import com.testng.base.BaseTest;
import com.testng.pages.AlertsPage;
import io.qameta.allure.*;
import org.testng.Assert;
import org.testng.annotations.Test;

@Epic("Web Interface Interactions")
@Feature("Alert Handling")
public class AlertTests extends BaseTest {

    @Test(description = "Verify handling of Prompt Alert with text input")
    @Severity(SeverityLevel.NORMAL)
    @Description("Test navigates to alerts page, triggers a prompt, enters a name, and verifies the output text.")
    @Story("User can enter text into prompt alerts")
    public void testAlertWithTextbox() {
        AlertsPage alertsPage = new AlertsPage(driver);
        String testName = "Aleksandre Jikia";

        alertsPage.navigateTo();
        alertsPage.clickAlertWithTextboxTab();
        alertsPage.clickPromptButton();
        alertsPage.handlePromptAlert(testName);

        String actualText = alertsPage.getResultText();
        String expectedText = "Hello " + testName + " How are you today";

        Assert.assertEquals(actualText, expectedText, "Result text did not match.");
        Assert.assertTrue(actualText.contains(testName), "Result should contain the name: " + testName);
    }
}
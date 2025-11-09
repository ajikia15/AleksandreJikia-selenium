package com.testng.tests;

import com.testng.base.BaseTest;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.Assert;
import org.testng.annotations.Test;

public class AlertTests extends BaseTest {

    @Test
    public void testAlertWithTextbox() {
        // Open the page
        driver.get("https://demo.automationtesting.in/Alerts.html");

        // Choose alert with textbox tab
        WebElement alertWithTextboxTab = driver.findElement(
            By.xpath("//a[@href='#Textbox']")
        );
        alertWithTextboxTab.click();

        // Wait for the button to be clickable
        WebElement alertButton = wait.until(
            ExpectedConditions.elementToBeClickable(
                By.xpath("//button[contains(@class,'btn-info') and @onclick='promptbox()']")
            )
        );

        // Click button that throws alert
        alertButton.click();

        // Wait for alert to be present
        wait.until(ExpectedConditions.alertIsPresent());

        // Switch to alert and send keys
        String testName = "Aleksandre Jikia";
        driver.switchTo().alert().sendKeys(testName);

        // Accept alert
        driver.switchTo().alert().accept();

        // Verify the result text
        WebElement resultText = wait.until(
            ExpectedConditions.visibilityOfElementLocated(
                By.id("demo1")
            )
        );

        String actualText = resultText.getText();
        String expectedText = "Hello " + testName + " How are you today";

        Assert.assertEquals(actualText, expectedText, 
            "The result text should contain the provided name");

        // Additional assertion to verify the name is present
        Assert.assertTrue(actualText.contains(testName), 
            "Result should contain the name: " + testName);
    }
}

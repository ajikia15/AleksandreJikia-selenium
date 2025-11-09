package com.testng.tests;

import com.testng.base.BaseTest;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.Assert;
import org.testng.annotations.Test;

public class FormTests extends BaseTest {

    @Test
    public void testAutomationPracticeForm() {
        driver.get("https://demoqa.com/automation-practice-form");

        WebElement firstName = driver.findElement(By.id("firstName"));
        firstName.sendKeys("Aleksandre");

        WebElement lastName = driver.findElement(By.id("lastName"));
        lastName.sendKeys("Jikia");

        WebElement email = driver.findElement(By.id("userEmail"));
        email.sendKeys("22100603@ibsu.edu.ge");

        WebElement genderMale = driver.findElement(By.xpath("//label[@for='gender-radio-1']"));
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", genderMale);

        WebElement mobile = driver.findElement(By.id("userNumber"));
        mobile.sendKeys("1234567890");

        WebElement dateOfBirth = driver.findElement(By.id("dateOfBirthInput"));
        dateOfBirth.click();

        WebElement monthDropdown = driver.findElement(By.className("react-datepicker__month-select"));
        monthDropdown.click();
        WebElement monthOption = driver.findElement(By.xpath("//select[@class='react-datepicker__month-select']//option[@value='5']"));
        monthOption.click();

        WebElement yearDropdown = driver.findElement(By.className("react-datepicker__year-select"));
        yearDropdown.click();
        WebElement yearOption = driver.findElement(By.xpath("//select[@class='react-datepicker__year-select']//option[@value='1990']"));
        yearOption.click();

        WebElement day = driver.findElement(By.xpath("//div[contains(@class,'react-datepicker__day--015') and not(contains(@class,'outside-month'))]"));
        day.click();

        WebElement subjects = driver.findElement(By.id("subjectsInput"));
        subjects.sendKeys("Maths");
        subjects.sendKeys(Keys.ENTER);
        subjects.sendKeys("English");
        subjects.sendKeys(Keys.ENTER);

        WebElement hobbySports = driver.findElement(By.xpath("//label[@for='hobbies-checkbox-1']"));
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", hobbySports);

        WebElement hobbyReading = driver.findElement(By.xpath("//label[@for='hobbies-checkbox-2']"));
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", hobbyReading);

        WebElement currentAddress = driver.findElement(By.id("currentAddress"));
        currentAddress.sendKeys("naxalovka");

        WebElement stateDropdown = driver.findElement(By.id("state"));
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", stateDropdown);

        stateDropdown.click();
        WebElement stateOption = driver.findElement(By.xpath("//div[contains(@id,'react-select-3-option') and text()='NCR']"));
        wait.until(ExpectedConditions.elementToBeClickable(stateOption));
        stateOption.click();

        WebElement cityDropdown = driver.findElement(By.id("city"));
        cityDropdown.click();
        WebElement cityOption = driver.findElement(By.xpath("//div[contains(@id,'react-select-4-option') and text()='Delhi']"));
        wait.until(ExpectedConditions.elementToBeClickable(cityOption));
        cityOption.click();

        WebElement submitButton = driver.findElement(By.id("submit"));
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", submitButton);

        WebElement modal = wait.until(ExpectedConditions.visibilityOfElementLocated(By.className("modal-content")));
        Assert.assertTrue(modal.isDisplayed(), "Modal should be displayed");

        WebElement modalTitle = driver.findElement(By.id("example-modal-sizes-title-lg"));
        Assert.assertEquals(modalTitle.getText(), "Thanks for submitting the form", "Modal title should match");
        verifyTableRow("Student Name", "Aleksandre Jikia");
        verifyTableRow("Student Email", "22100603@ibsu.edu.ge");
        verifyTableRow("Gender", "Male");
        verifyTableRow("Mobile", "1234567890");
        verifyTableRow("Date of Birth", "15 June,1990");
        verifyTableRow("Subjects", "Maths, English");
        verifyTableRow("Hobbies", "Sports, Reading");
        verifyTableRow("Address", "naxalovka");
        verifyTableRow("State and City", "NCR Delhi");
    }

    private void verifyTableRow(String label, String expectedValue) {
        WebElement row = driver.findElement(By.xpath(
            "//td[text()='" + label + "']/following-sibling::td"
        ));
        String actualValue = row.getText();
        Assert.assertEquals(actualValue, expectedValue, 
            label + " should match the submitted value");
    }
}

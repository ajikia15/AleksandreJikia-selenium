package com.testng.pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class AlertsPage {
    private WebDriver driver;
    private WebDriverWait wait;

    // Locators
    private By alertTextboxTab = By.xpath("//a[@href='#Textbox']");
    private By promptButton = By.xpath("//button[contains(@class,'btn-info') and @onclick='promptbox()']");
    private By resultText = By.id("demo1");

    public AlertsPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    @Step("Navigate to Alerts Page")
    public void navigateTo() {
        driver.get("https://demo.automationtesting.in/Alerts.html");
    }

    @Step("Click 'Alert with Textbox' tab")
    public void clickAlertWithTextboxTab() {
        driver.findElement(alertTextboxTab).click();
    }

    @Step("Click the button to trigger the prompt alert")
    public void clickPromptButton() {
        wait.until(ExpectedConditions.elementToBeClickable(promptButton)).click();
    }

    @Step("Enter '{text}' into the alert and accept it")
    public void handlePromptAlert(String text) {
        wait.until(ExpectedConditions.alertIsPresent());
        driver.switchTo().alert().sendKeys(text);
        driver.switchTo().alert().accept();
    }

    @Step("Get the result message displayed on the page")
    public String getResultText() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(resultText)).getText();
    }
}
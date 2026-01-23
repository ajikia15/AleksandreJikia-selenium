package com.testng.pages;

import io.qameta.allure.Step;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class PracticeFormPage {
    private WebDriver driver;
    private WebDriverWait wait;
    private JavascriptExecutor js;

    // Locators
    private By firstNameInput = By.id("firstName");
    private By lastNameInput = By.id("lastName");
    private By emailInput = By.id("userEmail");
    private By maleGenderRadio = By.xpath("//label[@for='gender-radio-1']");
    private By mobileInput = By.id("userNumber");
    private By dobInput = By.id("dateOfBirthInput");
    private By monthSelect = By.className("react-datepicker__month-select");
    private By yearSelect = By.className("react-datepicker__year-select");
    private By subjectsInput = By.id("subjectsInput");
    private By sportsCheckbox = By.xpath("//label[@for='hobbies-checkbox-1']");
    private By readingCheckbox = By.xpath("//label[@for='hobbies-checkbox-2']");
    private By currentAddressInput = By.id("currentAddress");
    private By stateDropdown = By.id("state");
    private By cityDropdown = By.id("city");
    private By submitBtn = By.id("submit");
    private By modalTitle = By.id("example-modal-sizes-title-lg");

    public PracticeFormPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        this.js = (JavascriptExecutor) driver;
    }

    @Step("Navigate to Automation Practice Form")
    public void navigateTo() {
        driver.get("https://demoqa.com/automation-practice-form");
    }

    @Step("Fill personal details: {first} {last}, {email}, {mobile}")
    public void fillPersonalDetails(String first, String last, String email, String mobile) {
        driver.findElement(firstNameInput).sendKeys(first);
        driver.findElement(lastNameInput).sendKeys(last);
        driver.findElement(emailInput).sendKeys(email);
        driver.findElement(mobileInput).sendKeys(mobile);
    }

    @Step("Select Gender: Male")
    public void selectGenderMale() {
        WebElement gender = driver.findElement(maleGenderRadio);
        js.executeScript("arguments[0].click();", gender);
    }

    @Step("Set Date of Birth: {year}-{month}-{day}")
    public void setDateOfBirth(String year, String monthValue, String dayClass) {
        driver.findElement(dobInput).click();

        driver.findElement(monthSelect).click();
        driver.findElement(By.xpath("//select[@class='react-datepicker__month-select']//option[@value='" + monthValue + "']")).click();

        driver.findElement(yearSelect).click();
        driver.findElement(By.xpath("//select[@class='react-datepicker__year-select']//option[@value='" + year + "']")).click();

        driver.findElement(By.xpath("//div[contains(@class,'" + dayClass + "') and not(contains(@class,'outside-month'))]")).click();
    }

    @Step("Add subjects: {subject1}, {subject2}")
    public void enterSubjects(String subject1, String subject2) {
        WebElement subject = driver.findElement(subjectsInput);
        subject.sendKeys(subject1);
        subject.sendKeys(Keys.ENTER);
        subject.sendKeys(subject2);
        subject.sendKeys(Keys.ENTER);
    }

    @Step("Select Hobbies: Sports and Reading")
    public void selectHobbies() {
        js.executeScript("arguments[0].click();", driver.findElement(sportsCheckbox));
        js.executeScript("arguments[0].click();", driver.findElement(readingCheckbox));
    }

    @Step("Enter Address: {address}")
    public void enterAddress(String address) {
        driver.findElement(currentAddressInput).sendKeys(address);
    }

    @Step("Select State: {stateName} and City: {cityName}")
    public void selectStateAndCity(String stateName, String cityName) {
        WebElement state = driver.findElement(stateDropdown);
        js.executeScript("arguments[0].scrollIntoView(true);", state);
        state.click();

        WebElement stateOpt = driver.findElement(By.xpath("//div[contains(@id,'react-select-3-option') and text()='" + stateName + "']"));
        wait.until(ExpectedConditions.elementToBeClickable(stateOpt)).click();

        WebElement city = driver.findElement(cityDropdown);
        city.click();
        WebElement cityOpt = driver.findElement(By.xpath("//div[contains(@id,'react-select-4-option') and text()='" + cityName + "']"));
        wait.until(ExpectedConditions.elementToBeClickable(cityOpt)).click();
    }

    @Step("Click Submit Button")
    public void submitForm() {
        WebElement submit = driver.findElement(submitBtn);
        // Sometimes ads block the button, so JS click is safer here
        js.executeScript("arguments[0].click();", submit);
    }

    @Step("Get Submission Modal Title")
    public String getModalTitle() {
        WebElement modal = wait.until(ExpectedConditions.visibilityOfElementLocated(By.className("modal-content")));
        return driver.findElement(modalTitle).getText();
    }

    @Step("Verify value in results table for '{label}'")
    public String getSubmissionRowValue(String label) {
        WebElement row = driver.findElement(By.xpath("//td[text()='" + label + "']/following-sibling::td"));
        return row.getText();
    }
}
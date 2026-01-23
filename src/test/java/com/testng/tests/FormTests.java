package com.testng.tests;

import com.testng.base.BaseTest;
import com.testng.pages.PracticeFormPage;
import io.qameta.allure.*;
import org.testng.Assert;
import org.testng.annotations.Test;

@Epic("Web Interface Interactions")
@Feature("Forms")
public class FormTests extends BaseTest {

    @Test(description = "Verify successful submission of Automation Practice Form")
    @Severity(SeverityLevel.CRITICAL)
    @Description("Fills out all fields in the practice form (Personal info, Date, Subjects, Hobbies, Location) and validates the submission modal.")
    @Story("User can submit a comprehensive registration form")
    public void testAutomationPracticeForm() {
        PracticeFormPage formPage = new PracticeFormPage(driver);

        formPage.navigateTo();

        formPage.fillPersonalDetails("Aleksandre", "Jikia", "22100603@ibsu.edu.ge", "1234567890");
        formPage.selectGenderMale();

        formPage.setDateOfBirth("1990", "5", "react-datepicker__day--015");

        formPage.enterSubjects("Maths", "English");
        formPage.selectHobbies();
        formPage.enterAddress("naxalovka");
        formPage.selectStateAndCity("NCR", "Delhi");

        formPage.submitForm();

        Assert.assertEquals(formPage.getModalTitle(), "Thanks for submitting the form", "Modal title mismatch");

        verifyData(formPage, "Student Name", "Aleksandre Jikia");
        verifyData(formPage, "Student Email", "22100603@ibsu.edu.ge");
        verifyData(formPage, "Gender", "Male");
        verifyData(formPage, "Mobile", "1234567890");
        verifyData(formPage, "Date of Birth", "15 June,1990");
        verifyData(formPage, "Subjects", "Maths, English");
        verifyData(formPage, "Hobbies", "Sports, Reading");
        verifyData(formPage, "Address", "naxalovka");
        verifyData(formPage, "State and City", "NCR Delhi");
    }

    @Step("Verify that '{label}' equals '{expectedValue}'")
    private void verifyData(PracticeFormPage page, String label, String expectedValue) {
        Assert.assertEquals(page.getSubmissionRowValue(label), expectedValue, label + " mismatch");
    }
}
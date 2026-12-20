
package com.exam.tests;

import org.openqa.selenium.By;
import org.openqa.selenium.Alert;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;
import org.testng.annotations.Test;

public class AdminTest extends BaseTest {

    // Admin login helper method
    public void adminLogin() {

        Select userType = new Select(
            driver.findElement(By.id("userType"))
        );

        userType.selectByValue("admin");

        driver.findElement(By.id("loginUsername"))
              .sendKeys("admin");

        driver.findElement(By.id("loginPassword"))
              .sendKeys("admin123");

        driver.findElement(By.id("loginBtn")).click();
    }

    // Test 1: Verify Admin Login
    @Test(priority = 1)
    public void verifyAdminLogin() {

        adminLogin();

        Assert.assertTrue(
            driver.findElement(By.id("adminDashboard")).isDisplayed(),
            "Admin Dashboard is not displayed"
        );

        System.out.println("Admin Login Successful");
    }

    // Test 2: Verify Admin Dashboard
    @Test(priority = 2)
    public void verifyAdminDashboard() {

        adminLogin();

        String heading = driver.findElement(
            By.cssSelector("#adminDashboard h2")
        ).getText();

        Assert.assertEquals(
            heading,
            "Admin Dashboard"
        );

        System.out.println("Admin Dashboard Verified");
    }

    // Test 3: Verify Registered Students
    @Test(priority = 3)
    public void verifyRegisteredStudents() {

        adminLogin();

        String studentCount = driver.findElement(
            By.id("totalStudents")
        ).getText();

        Assert.assertTrue(
            Integer.parseInt(studentCount) > 0,
            "No registered students found"
        );

        Assert.assertTrue(
            driver.findElement(By.id("studentTable")).isDisplayed()
        );

        System.out.println(
            "Registered Students: " + studentCount
        );
    }

    // Test 4: Verify Examination Questions
    @Test(priority = 4)
    public void verifyExaminationQuestions() {

        adminLogin();

        String questionCount = driver.findElement(
            By.id("totalQuestionsAdmin")
        ).getText();

        Assert.assertTrue(
            Integer.parseInt(questionCount) > 0,
            "No examination questions found"
        );

        System.out.println(
            "Total Examination Questions: " + questionCount
        );
    }

    // Test 5: Add New Examination Question
    @Test(priority = 5)
    public void addExaminationQuestion() {

        adminLogin();

        driver.findElement(By.id("newQuestion"))
              .sendKeys("Which keyword is used to define a constant in Java?");

        driver.findElement(By.id("optionA"))
              .sendKeys("static");

        driver.findElement(By.id("optionB"))
              .sendKeys("final");

        driver.findElement(By.id("optionC"))
              .sendKeys("void");

        driver.findElement(By.id("optionD"))
              .sendKeys("new");

        Select correctOption = new Select(
            driver.findElement(By.id("correctOption"))
        );

        correctOption.selectByValue("1");

        driver.findElement(By.id("addQuestionBtn")).click();

        String message = driver.findElement(
            By.id("questionMessage")
        ).getText();

        Assert.assertEquals(
            message,
            "Question added successfully!"
        );

        System.out.println("New Question Added Successfully");
    }

    // Test 6: Delete Examination Question
    @Test(priority = 6)
    public void deleteExaminationQuestion() {

        adminLogin();

        int beforeCount = driver.findElements(
            By.cssSelector("#adminQuestionList .card")
        ).size();

        Assert.assertTrue(
            beforeCount > 0,
            "No questions available to delete"
        );

        driver.findElement(
            By.cssSelector("#adminQuestionList button")
        ).click();

        Alert alert = driver.switchTo().alert();
        alert.accept();

        int afterCount = driver.findElements(
            By.cssSelector("#adminQuestionList .card")
        ).size();

        Assert.assertEquals(
            afterCount,
            beforeCount - 1,
            "Question was not deleted"
        );

        System.out.println("Question Deleted Successfully");
    }

    // Test 7: Verify Student Examination Results
    @Test(priority = 7)
    public void verifyStudentResults() {

        adminLogin();

        Assert.assertTrue(
            driver.findElement(By.id("adminResultTable")).isDisplayed(),
            "Student Results section is not displayed"
        );

        String resultCount = driver.findElement(
            By.id("totalResults")
        ).getText();

        System.out.println(
            "Total Student Results: " + resultCount
        );

        System.out.println("Student Results Section Verified");
    }

    // Test 8: Verify Admin Logout
    @Test(priority = 8)
    public void verifyAdminLogout() {

        adminLogin();

        driver.findElement(By.id("adminLogout")).click();

        Assert.assertTrue(
            driver.findElement(By.id("authPage")).isDisplayed(),
            "Login page is not displayed after logout"
        );

        System.out.println("Admin Logout Successful");
    }
}

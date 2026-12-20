
package com.exam.tests;

import org.openqa.selenium.By;
import org.openqa.selenium.Alert;
import org.testng.Assert;
import org.testng.annotations.Test;

public class ResultTest extends BaseTest {

    // Login as student
    public void studentLogin() {

        driver.findElement(By.id("loginUsername"))
              .sendKeys("student123");

        driver.findElement(By.id("loginPassword"))
              .sendKeys("student@123");

        driver.findElement(By.id("loginBtn")).click();
    }

    // Start exam and submit without selecting answers
    public void submitExamWithoutAnswers() {

        studentLogin();

        driver.findElement(By.id("startExamBtn")).click();

        driver.findElement(By.id("submitExamBtn")).click();

        Alert alert = driver.switchTo().alert();
        alert.accept();
    }

    // Test 1: Verify Result Page
    @Test(priority = 1)
    public void verifyResultPage() {

        submitExamWithoutAnswers();

        Assert.assertTrue(
            driver.findElement(By.id("resultPage")).isDisplayed(),
            "Result page is not displayed"
        );

        System.out.println("Result Page Displayed Successfully");
    }

    // Test 2: Verify Total Questions
    @Test(priority = 2)
    public void verifyTotalQuestions() {

        submitExamWithoutAnswers();

        String total = driver.findElement(
            By.id("resultTotal")
        ).getText();

        Assert.assertTrue(
            Integer.parseInt(total) > 0,
            "Total questions should be greater than zero"
        );

        System.out.println("Total Questions: " + total);
    }

    // Test 3: Verify Correct Answers
    @Test(priority = 3)
    public void verifyCorrectAnswers() {

        submitExamWithoutAnswers();

        String correct = driver.findElement(
            By.id("correctAnswers")
        ).getText();

        Assert.assertEquals(
            correct,
            "0",
            "Correct answers should be zero when no answers are selected"
        );

        System.out.println("Correct Answers Verified");
    }

    // Test 4: Verify Wrong Answers
    @Test(priority = 4)
    public void verifyWrongAnswers() {

        submitExamWithoutAnswers();

        String wrong = driver.findElement(
            By.id("wrongAnswers")
        ).getText();

        String total = driver.findElement(
            By.id("resultTotal")
        ).getText();

        Assert.assertEquals(
            wrong,
            total,
            "All unanswered questions should be counted as wrong"
        );

        System.out.println("Wrong Answers Verified");
    }

    // Test 5: Verify Examination Score
    @Test(priority = 5)
    public void verifyExamScore() {

        submitExamWithoutAnswers();

        String score = driver.findElement(
            By.id("resultScore")
        ).getText();

        Assert.assertTrue(
            score.startsWith("0 / "),
            "Score should be zero when no answers are selected"
        );

        System.out.println("Examination Score: " + score);
    }

    // Test 6: Verify PASS/FAIL Status
    @Test(priority = 6)
    public void verifyFailStatus() {

        submitExamWithoutAnswers();

        String status = driver.findElement(
            By.id("passStatus")
        ).getText();

        Assert.assertEquals(
            status,
            "Result: FAIL",
            "Student should fail when no answers are selected"
        );

        System.out.println("FAIL Status Verified Successfully");
    }

    // Test 7: Verify Back to Dashboard
    @Test(priority = 7)
    public void verifyBackToDashboard() {

        submitExamWithoutAnswers();

        driver.findElement(
            By.id("backDashboardBtn")
        ).click();

        Assert.assertTrue(
            driver.findElement(By.id("studentDashboard")).isDisplayed(),
            "Student Dashboard is not displayed"
        );

        System.out.println("Back to Dashboard Successful");
    }

}

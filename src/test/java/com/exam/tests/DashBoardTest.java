
package com.exam.tests;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;

public class DashBoardTest extends BaseTest {

    // Test 1: Verify Student DashBoard
    @Test(priority = 1)
    public void verifyDashboard() {

        driver.findElement(By.id("loginUsername"))
              .sendKeys("student123");

        driver.findElement(By.id("loginPassword"))
              .sendKeys("student@123");

        driver.findElement(By.id("loginBtn")).click();

        Assert.assertTrue(
            driver.findElement(By.id("studentDashboard")).isDisplayed(),
            "Student Dashboard is not displayed"
        );

        System.out.println("Student Dashboard Displayed Successfully");
    }


    // Test 2: Verify Student Name
    @Test(priority = 2)
    public void verifyStudentName() {

        driver.findElement(By.id("loginUsername"))
              .sendKeys("student123");

        driver.findElement(By.id("loginPassword"))
              .sendKeys("student@123");

        driver.findElement(By.id("loginBtn")).click();

        String name = driver.findElement(
            By.id("studentName")
        ).getText();

        Assert.assertEquals(name, "Demo Student");

        System.out.println("Student Name Verified Successfully");
    }


    // Test 3: Verify Student Username
    @Test(priority = 3)
    public void verifyStudentUsername() {

        driver.findElement(By.id("loginUsername"))
              .sendKeys("student123");

        driver.findElement(By.id("loginPassword"))
              .sendKeys("student@123");

        driver.findElement(By.id("loginBtn")).click();

        String username = driver.findElement(
            By.id("studentUsername")
        ).getText();

        Assert.assertEquals(username, "student123");

        System.out.println("Student Username Verified Successfully");
    }


    // Test 4: Verify Student Email
    @Test(priority = 4)
    public void verifyStudentEmail() {

        driver.findElement(By.id("loginUsername"))
              .sendKeys("student123");

        driver.findElement(By.id("loginPassword"))
              .sendKeys("student@123");

        driver.findElement(By.id("loginBtn")).click();

        String email = driver.findElement(
            By.id("studentEmail")
        ).getText();

        Assert.assertEquals(email, "student@gmail.com");

        System.out.println("Student Email Verified Successfully");
    }


    // Test 5: Verify Available Examination
    @Test(priority = 5)
    public void verifyAvailableExam() {

        driver.findElement(By.id("loginUsername"))
              .sendKeys("student123");

        driver.findElement(By.id("loginPassword"))
              .sendKeys("student@123");

        driver.findElement(By.id("loginBtn")).click();

        String examCount = driver.findElement(
            By.id("examQuestionCount")
        ).getText();

        Assert.assertEquals(examCount, "5");

        System.out.println("Available Examination Verified Successfully");
    }

}

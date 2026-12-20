
package com.exam.tests;

import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;
import org.testng.annotations.Test;

public class LoginTest extends BaseTest {

    // Test 1: Valid Student Login
    @Test(priority = 1)
    public void validStudentLogin() {

        driver.findElement(By.id("loginUsername"))
              .sendKeys("student123");

        driver.findElement(By.id("loginPassword"))
              .sendKeys("student@123");

        driver.findElement(By.id("loginBtn")).click();

        Assert.assertTrue(
            driver.findElement(By.id("studentDashboard")).isDisplayed()
        );

        System.out.println("Student Login Successful");
    }

    // Test 2: Invalid Student Login
    @Test(priority = 2)
    public void invalidStudentLogin() {

        driver.findElement(By.id("loginUsername"))
              .sendKeys("wronguser");

        driver.findElement(By.id("loginPassword"))
              .sendKeys("wrong123");

        driver.findElement(By.id("loginBtn")).click();

        String message = driver.findElement(
            By.id("loginMessage")
        ).getText();

        Assert.assertEquals(
            message, "Invalid Student Username or Password."
        );

        System.out.println("Invalid Login Test Passed");
    }

    // Test 3: Admin Login
    @Test(priority = 3)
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

        Assert.assertTrue(
            driver.findElement(By.id("adminDashboard")).isDisplayed()
        );

        System.out.println("Admin Login Successful");
    }

    // Test 4: Empty Login Fields
    @Test(priority = 4)
    public void emptyLoginFields() {

        driver.findElement(By.id("loginBtn")).click();

        String message = driver.findElement(
            By.id("loginMessage")
        ).getText();

        Assert.assertEquals(
            message, "Invalid Student Username or Password."
        );

        System.out.println("Empty Login Test Passed");
    }
}

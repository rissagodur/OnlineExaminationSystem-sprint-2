
package com.exam.tests;

import java.io.File;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import org.testng.annotations.BeforeMethod;
import org.testng.annotations.AfterMethod;

import java.time.Duration;

public class BaseTest {

    WebDriver driver;

    @BeforeMethod
    public void setup() {

        driver = new ChromeDriver();

        driver.manage().window().maximize();

        driver.manage().timeouts()
               .implicitlyWait(Duration.ofSeconds(10));

        // Open our local examination website
        File file = new File("index.html");

        driver.get(file.toURI().toString());

        System.out.println("Online Examination Website Opened");

    }

    @AfterMethod
    public void tearDown() {

        if (driver != null) {

           // driver.quit();

            System.out.println("Browser Closed");

        }

    }
}


package com.exam.tests;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.Alert;
import org.testng.Assert;
import org.testng.annotations.Test;

public class ExaminationTest extends BaseTest {

    // Login helper method
    public void studentLogin() {

        driver.findElement(By.id("loginUsername"))
              .sendKeys("student123");

        driver.findElement(By.id("loginPassword"))
              .sendKeys("student@123");

        driver.findElement(By.id("loginBtn")).click();
    }

    // Helper method to get current question text
    public String getQuestionText() {

        return driver.findElement(
            By.cssSelector("#questionArea h3")
        ).getText();
    }

    // Test 1: Start Examination
    @Test(priority = 1)
    public void verifyStartExam() {

        studentLogin();

        driver.findElement(By.id("startExamBtn")).click();

        Assert.assertTrue(
            driver.findElement(By.id("examPage")).isDisplayed()
        );

        System.out.println("Examination Started Successfully");
    }

    // Test 2: Display Question
    @Test(priority = 2)
    public void verifyQuestionDisplay() {

        studentLogin();

        driver.findElement(By.id("startExamBtn")).click();

        String question = getQuestionText();

        Assert.assertFalse(
            question.isEmpty(),
            "Question text is empty"
        );

        System.out.println("Question Displayed: " + question);
    }

    // Test 3: Select Answer
    @Test(priority = 3)
    public void verifyAnswerSelection() {

        studentLogin();

        driver.findElement(By.id("startExamBtn")).click();

        WebElement answer = driver.findElement(
            By.cssSelector("#questionArea input[name='answer']")
        );

        answer.click();

        Assert.assertTrue(
            answer.isSelected(),
            "Answer was not selected"
        );

        System.out.println("Answer Selected Successfully");
    }

    // Test 4: Next Question
    @Test(priority = 4)
    public void verifyNextQuestion() {

        studentLogin();

        driver.findElement(By.id("startExamBtn")).click();

        String firstQuestion = getQuestionText();

        driver.findElement(By.id("nextBtn")).click();

        String secondQuestion = getQuestionText();

        Assert.assertNotEquals(
            firstQuestion,
            secondQuestion,
            "Next button did not change the question"
        );

        System.out.println("Next Question Navigation Successful");
    }

    // Test 5: Previous Question
    @Test(priority = 5)
    public void verifyPreviousQuestion() {

        studentLogin();

        driver.findElement(By.id("startExamBtn")).click();

        String firstQuestion = getQuestionText();

        driver.findElement(By.id("nextBtn")).click();

        driver.findElement(By.id("previousBtn")).click();

        String returnedQuestion = getQuestionText();

        Assert.assertEquals(
            returnedQuestion,
            firstQuestion,
            "Previous button did not return to the first question"
        );

        System.out.println("Previous Question Navigation Successful");
    }

    // Test 6: Submit Examination
    @Test(priority = 6)
    public void verifySubmitExam() {

        studentLogin();

        driver.findElement(By.id("startExamBtn")).click();

        driver.findElement(By.id("submitExamBtn")).click();

        // Handle JavaScript confirmation popup
        Alert alert = driver.switchTo().alert();

        alert.accept();

        Assert.assertTrue(
            driver.findElement(By.id("resultPage")).isDisplayed(),
            "Result page is not displayed"
        );

        System.out.println("Examination Submitted Successfully");
    }

}

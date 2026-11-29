
package ui;

import reporting.ExtentManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.time.Duration;

public class Registerlogin {

    @Test
    public void verifyUserRegistrationAndLogin() {

        ExtentManager.initializeReport();
        ExtentManager.createTest("User Registration and Login Flow");

        WebDriver driver = new ChromeDriver();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

        String username = "testuser" + System.currentTimeMillis();
        String password = "Test12345";

        try {

            // Step 1: Open DemoBlaze
            driver.manage().window().maximize();
            driver.get("https://www.demoblaze.com/");

            ExtentManager.logInfo("Opened DemoBlaze homepage");
            ExtentManager.captureScreenshot(driver, "01_homepage");

            // Step 2: Click Sign Up
            wait.until(ExpectedConditions.elementToBeClickable(
                    By.id("signin2"))).click();

            // Step 3: Wait for Sign Up modal
            wait.until(ExpectedConditions.visibilityOfElementLocated(
                    By.id("sign-username")));

            ExtentManager.logInfo("Sign Up modal opened");
            ExtentManager.captureScreenshot(driver, "02_signup_modal");

            // Step 4: Enter registration details
            driver.findElement(By.id("sign-username")).sendKeys(username);
            driver.findElement(By.id("sign-password")).sendKeys(password);

            ExtentManager.logInfo("Entered registration credentials");

            // Step 5: Submit registration
            driver.findElement(By.xpath("//button[text()='Sign up']")).click();

            // Step 6: Verify registration alert
            wait.until(ExpectedConditions.alertIsPresent());

            String signupAlert = driver.switchTo().alert().getText();

            Assert.assertEquals(signupAlert, "Sign up successful.",
                    "Registration alert should match");

            driver.switchTo().alert().accept();

            ExtentManager.logPass("User registration successful");
            ExtentManager.captureScreenshot(driver, "03_registration_success");

            System.out.println("User registered successfully: " + username);

            // Step 7: Click Log In
            wait.until(ExpectedConditions.elementToBeClickable(
                    By.id("login2"))).click();

            // Step 8: Wait for Login modal
            wait.until(ExpectedConditions.visibilityOfElementLocated(
                    By.id("loginusername")));

            ExtentManager.logInfo("Login modal opened");
            ExtentManager.captureScreenshot(driver, "04_login_modal");

            // Step 9: Enter login credentials
            driver.findElement(By.id("loginusername")).sendKeys(username);
            driver.findElement(By.id("loginpassword")).sendKeys(password);

            ExtentManager.logInfo("Entered login credentials");

            // Step 10: Submit login
            driver.findElement(By.xpath("//button[text()='Log in']")).click();

            // Step 11: Verify successful login
            wait.until(ExpectedConditions.visibilityOfElementLocated(
                    By.id("nameofuser")));

            String welcomeMessage = driver.findElement(
                    By.id("nameofuser")).getText();

            Assert.assertTrue(welcomeMessage.contains(username),
                    "Logged-in username should be displayed");

            ExtentManager.logPass("Login successful");
            ExtentManager.captureScreenshot(driver, "05_login_success");

            System.out.println("Login successful! " + welcomeMessage);

            ExtentManager.logPass(
                    "Registration and Login flow completed successfully");

        } catch (AssertionError e) {

            ExtentManager.logFail("Assertion failed: " + e.getMessage());
            ExtentManager.captureScreenshot(driver, "failure");
            throw e;

        } catch (Exception e) {

            ExtentManager.logFail("Test failed: " + e.getMessage());
            ExtentManager.captureScreenshot(driver, "failure");
            throw new RuntimeException(e);

        } finally {

            driver.quit();
            ExtentManager.flushReport();
        }
    }
}

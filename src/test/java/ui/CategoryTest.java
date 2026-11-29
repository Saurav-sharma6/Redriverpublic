
package ui;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.time.Duration;

public class CategoryTest {

    @Test
    public void verifyUserRegistrationAndLogin() {

        WebDriver driver = new ChromeDriver();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

        String username = "testuser" + System.currentTimeMillis();
        String password = "Test12345";

        try {

            // Step 1: Open DemoBlaze
            driver.manage().window().maximize();
            driver.get("https://www.demoblaze.com/");

            // Step 2: Click Sign Up
            wait.until(ExpectedConditions.elementToBeClickable(
                    By.id("signin2"))).click();

            // Step 3: Wait for Sign Up modal
            wait.until(ExpectedConditions.visibilityOfElementLocated(
                    By.id("sign-username")));

            // Step 4: Enter registration details
            driver.findElement(By.id("sign-username")).sendKeys(username);
            driver.findElement(By.id("sign-password")).sendKeys(password);

            // Step 5: Submit registration
            driver.findElement(By.xpath("//button[text()='Sign up']")).click();

            // Step 6: Verify registration alert
            wait.until(ExpectedConditions.alertIsPresent());

            String signupAlert = driver.switchTo().alert().getText();

            Assert.assertEquals(signupAlert, "Sign up successful.");

            driver.switchTo().alert().accept();

            System.out.println("User registered successfully: " + username);

            // Step 7: Click Log In
            wait.until(ExpectedConditions.elementToBeClickable(
                    By.id("login2"))).click();

            // Step 8: Wait for Login modal
            wait.until(ExpectedConditions.visibilityOfElementLocated(
                    By.id("loginusername")));

            // Step 9: Enter login credentials
            driver.findElement(By.id("loginusername")).sendKeys(username);
            driver.findElement(By.id("loginpassword")).sendKeys(password);

            // Step 10: Submit login
            driver.findElement(By.xpath("//button[text()='Log in']")).click();

            // Step 11: Verify successful login
            wait.until(ExpectedConditions.visibilityOfElementLocated(
                    By.id("nameofuser")));

            String welcomeMessage = driver.findElement(
                    By.id("nameofuser")).getText();

            Assert.assertTrue(welcomeMessage.contains(username),
                    "Logged-in username should be displayed");

            System.out.println("Login successful! " + welcomeMessage);

        } finally {
            driver.quit();
        }
    }
}

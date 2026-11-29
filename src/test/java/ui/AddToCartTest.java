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

public class AddToCartTest {

    @Test
    public void addProductToCart() {

        ExtentManager.initializeReport();
        ExtentManager.createTest("Add Samsung Galaxy S6 to Cart");

        WebDriver driver = new ChromeDriver();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        try {

            // Step 1: Open website
            driver.manage().window().maximize();
            driver.get("https://www.demoblaze.com/");

            Thread.sleep(2000);

            ExtentManager.logInfo("Opened DemoBlaze homepage");
            ExtentManager.captureScreenshot(driver, "01_homepage");

            // Step 2: Select product
            wait.until(ExpectedConditions.elementToBeClickable(
                    By.linkText("Samsung galaxy s6"))).click();

            Thread.sleep(2000);

            ExtentManager.logInfo("Selected Samsung Galaxy S6");
            ExtentManager.captureScreenshot(driver, "02_product");

            // Step 3: Verify product name
            String productName = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(
                            By.cssSelector(".name"))).getText();

            Assert.assertEquals(productName, "Samsung galaxy s6");

            ExtentManager.logPass("Product name verified successfully");

            // Step 4: Add product to cart
            wait.until(ExpectedConditions.elementToBeClickable(
                    By.linkText("Add to cart"))).click();

            wait.until(ExpectedConditions.alertIsPresent());
            driver.switchTo().alert().accept();

            ExtentManager.logPass("Product added to cart successfully");

            // Step 5: Navigate to cart
            wait.until(ExpectedConditions.elementToBeClickable(
                    By.id("cartur"))).click();

            Thread.sleep(2000);

            ExtentManager.captureScreenshot(driver, "03_cart");

            // Step 6: Verify cart
            String cartContent = driver.findElement(By.id("tbodyid")).getText();

            Assert.assertTrue(cartContent.contains("Samsung galaxy s6"),
                    "Product should be present in cart");

            ExtentManager.logPass("Cart contents verified successfully");

            ExtentManager.captureScreenshot(driver, "04_cart_verified");

        } catch (AssertionError e) {

            ExtentManager.logFail("Test assertion failed: " + e.getMessage());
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
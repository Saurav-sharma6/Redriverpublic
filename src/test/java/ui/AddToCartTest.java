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
    public void completePurchaseFlow() {

        ExtentManager.initializeReport();
        ExtentManager.createTest("Complete Purchase Flow - Samsung Galaxy S6");

        WebDriver driver = new ChromeDriver();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

        try {

            // Step 1: Open homepage
            driver.manage().window().maximize();
            driver.get("https://www.demoblaze.com/");

            ExtentManager.logInfo("Opened DemoBlaze homepage");
            ExtentManager.captureScreenshot(driver, "01_homepage");

            // Step 2: Select product
            wait.until(ExpectedConditions.elementToBeClickable(
                    By.linkText("Samsung galaxy s6"))).click();

            ExtentManager.logInfo("Selected Samsung Galaxy S6");
            ExtentManager.captureScreenshot(driver, "02_product");

            // Step 3: Verify product details
            String productName = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(
                            By.cssSelector(".name"))).getText();

            Assert.assertEquals(productName, "Samsung galaxy s6",
                    "Product name should match");

            ExtentManager.logPass("Product name verified");

            // Step 4: Add product to cart
            wait.until(ExpectedConditions.elementToBeClickable(
                    By.linkText("Add to cart"))).click();

            wait.until(ExpectedConditions.alertIsPresent());
            driver.switchTo().alert().accept();

            ExtentManager.logPass("Product added to cart");

            // Step 5: Navigate to cart
            wait.until(ExpectedConditions.elementToBeClickable(
                    By.id("cartur"))).click();

            // Step 6: Wait for cart product to load
            wait.until(ExpectedConditions.presenceOfElementLocated(
                    By.cssSelector("#tbodyid tr")));

            wait.until(ExpectedConditions.textToBePresentInElementLocated(
                    By.id("tbodyid"), "Samsung galaxy s6"));

            ExtentManager.captureScreenshot(driver, "03_cart");

            // Step 7: Verify cart contents
            String cartContent = driver.findElement(By.id("tbodyid")).getText();

            Assert.assertTrue(cartContent.contains("Samsung galaxy s6"),
                    "Product should be present in cart");

            ExtentManager.logPass("Cart contents verified");

            // Step 8: Click Place Order
            wait.until(ExpectedConditions.elementToBeClickable(
                    By.xpath("//button[text()='Place Order']"))).click();

            wait.until(ExpectedConditions.visibilityOfElementLocated(
                    By.id("orderModal")));

            ExtentManager.logInfo("Checkout form opened");
            ExtentManager.captureScreenshot(driver, "04_checkout_form");

            // Step 9: Fill checkout form
            wait.until(ExpectedConditions.visibilityOfElementLocated(
                    By.id("name"))).sendKeys("Test Customer");

            driver.findElement(By.id("country")).sendKeys("Canada");
            driver.findElement(By.id("city")).sendKeys("Winnipeg");
            driver.findElement(By.id("card")).sendKeys("1234567890123456");
            driver.findElement(By.id("month")).sendKeys("November");
            driver.findElement(By.id("year")).sendKeys("2026");

            ExtentManager.logInfo("Checkout form filled with test data");
            ExtentManager.captureScreenshot(driver, "05_checkout_filled");

            // Step 10: Submit purchase
            wait.until(ExpectedConditions.elementToBeClickable(
                    By.xpath("//button[text()='Purchase']"))).click();

            // Step 11: Verify purchase confirmation
            wait.until(ExpectedConditions.visibilityOfElementLocated(
                    By.cssSelector(".sweet-alert")));

            String confirmationMessage = driver.findElement(
                    By.cssSelector(".sweet-alert h2")).getText();

            Assert.assertEquals(confirmationMessage,
                    "Thank you for your purchase!",
                    "Purchase confirmation should be displayed");

            ExtentManager.logPass("Purchase confirmation verified");

            ExtentManager.captureScreenshot(driver, "06_purchase_confirmation");

            // Step 12: Close confirmation
            wait.until(ExpectedConditions.elementToBeClickable(
                    By.cssSelector(".sweet-alert .confirm"))).click();

            ExtentManager.logPass("Purchase flow completed successfully");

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

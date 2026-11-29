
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
    public void verifyPhonesCategory() throws InterruptedException {

        WebDriver driver = new ChromeDriver();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        try {
            // Step 1: Open website
            driver.get("https://www.demoblaze.com/");
            driver.manage().window().maximize();

            Thread.sleep(2000);

            // Step 2: Click Phones category
            wait.until(ExpectedConditions.elementToBeClickable(
                    By.xpath("//a[text()='Phones']"))).click();

            // Step 3: Wait for products to load
            wait.until(ExpectedConditions.visibilityOfElementLocated(
                    By.id("tbodyid")));

            Thread.sleep(2000);

            // Step 4: Verify a phone product is displayed
            boolean productDisplayed = driver.findElement(
                    By.linkText("Samsung galaxy s6")).isDisplayed();

            Assert.assertTrue(productDisplayed,
                    "Samsung Galaxy S6 should be displayed in Phones category");

            System.out.println("Phones category verified successfully!");

        } finally {
            Thread.sleep(2000);
            driver.quit();
        }
    }
}

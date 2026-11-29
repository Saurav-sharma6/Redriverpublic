package ui;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;


public class DemoBlazeTest {

    @Test
    public void verifyHomePageTitle() {

        WebDriver driver = new ChromeDriver();

        try {
            driver.get("https://www.demoblaze.com/");

            String title = driver.getTitle();


            System.out.println("Page title: " + title);

            Assert.assertTrue(title.contains("STORE"),
                    "Homepage title should contain STORE");

        } finally {
            driver.quit();
        }
    }
}

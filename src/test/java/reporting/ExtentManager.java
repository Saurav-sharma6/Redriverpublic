package reporting;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import java.io.File;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

public class ExtentManager {

    private static ExtentReports extent;
    private static ExtentTest test;

    // Create the report
    public static void initializeReport() {
        if (extent == null) {
            ExtentSparkReporter spark =
                    new ExtentSparkReporter("reports/index.html");

            extent = new ExtentReports();
            extent.attachReporter(spark);

            extent.setSystemInfo("Automation", "Selenium + Java");
            extent.setSystemInfo("Framework", "TestNG");
            extent.setSystemInfo("Project", "Red River Mutual Challenge");
        }
    }

    // Create a test entry in the report
    public static void createTest(String testName) {
        test = extent.createTest(testName);
    }

    // Log information
    public static void logInfo(String message) {
        test.info(message);
    }

    // Mark a step as passed
    public static void logPass(String message) {
        test.pass(message);
    }

    // Mark a step as failed
    public static void logFail(String message) {
        test.fail(message);
    }

    // Capture and attach screenshots
    public static void captureScreenshot(WebDriver driver, String screenshotName) {
        try {
            Path screenshotDirectory = Paths.get("reports", "screenshots");
            Files.createDirectories(screenshotDirectory);

            File source = ((TakesScreenshot) driver)
                    .getScreenshotAs(OutputType.FILE);

            Path destination = screenshotDirectory.resolve(screenshotName + ".png");
            Files.copy(source.toPath(), destination);

            test.addScreenCaptureFromPath("screenshots/" + screenshotName + ".png");

        } catch (Exception e) {
            test.warning("Screenshot could not be captured: " + e.getMessage());
        }
    }

    // Save the report
    public static void flushReport() {
        if (extent != null) {
            extent.flush();
        }
    }
}
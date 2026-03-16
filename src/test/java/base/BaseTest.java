package base;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import utils.ScreenshotUtils;

public class BaseTest {

    // This driver variable will be shared by all test classes that extend BaseTest
    protected WebDriver driver;

    @BeforeMethod
    public void setUp() {

        // This launches a new Chrome browser before every test method
        driver = new ChromeDriver();

        // This maximizes the browser window
        driver.manage().window().maximize();
    }

    @AfterMethod
    public void tearDown(ITestResult result) {

        // If the test failed, capture a screenshot using the test method name
        if (ITestResult.FAILURE == result.getStatus()) {
            ScreenshotUtils.captureScreenshot(driver, result.getName());
        }

        // If driver is not null, close the browser
        if (driver != null) {
            driver.quit();
        }
    }
}
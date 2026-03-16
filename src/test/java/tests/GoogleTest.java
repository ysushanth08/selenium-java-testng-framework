package tests;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class GoogleTest {

    @Test
    public void openGoogle() {

        // Launch Chrome browser
        WebDriver driver = new ChromeDriver();

        // Open Google website
        driver.get("https://www.google.com");

        // Maximize window
        driver.manage().window().maximize();

        // Print page title
        System.out.println(driver.getTitle());

        // Close browser
        driver.quit();
    }
}
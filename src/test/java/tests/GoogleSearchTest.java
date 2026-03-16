package tests;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

public class GoogleSearchTest {

    @Test
    public void searchInGoogle() {

        // Launch Chrome browser
        WebDriver driver = new ChromeDriver();

        // Open Google website
        driver.get("https://www.google.com");

        // Maximize browser window
        driver.manage().window().maximize();

        // Type text in Google search box and press Enter
        driver.findElement(By.name("q")).sendKeys("Selenium WebDriver", Keys.ENTER);

        // Get the page title after search
        String actualTitle = driver.getTitle();

        // Print title in console
        System.out.println(actualTitle);

        // Verify title contains searched text
        Assert.assertTrue(actualTitle.contains("Selenium WebDriver"));

        // Close browser
        driver.quit();
    }
}
package tests;

import base.BaseTest;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

public class CheckboxTest extends BaseTest {

    @Test
    public void checkboxTest() {
        driver.get("https://the-internet.herokuapp.com/checkboxes");

        WebElement checkbox1 = driver.findElement(By.cssSelector("input[type='checkbox']:nth-child(1)"));
        WebElement checkbox2 = driver.findElement(By.cssSelector("input[type='checkbox']:nth-child(3)"));

        Assert.assertTrue(checkbox2.isSelected(), "Checkbox 2 should be checked by default");

        if (!checkbox1.isSelected()) {
            checkbox1.click();
        }

        Assert.assertTrue(checkbox1.isSelected(), "Checkbox 1 should now be checked");
    }
}
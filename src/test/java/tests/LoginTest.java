package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.LoginPage;

public class LoginTest extends BaseTest {

    @Test
    public void validLoginTest() {

        // This creates an object of LoginPage so I can call page methods
        LoginPage loginPage = new LoginPage(driver);

        // This opens the login page
        loginPage.openLoginPage();

        // This logs in with valid credentials
        loginPage.login("tomsmith", "SuperSecretPassword!");

        // This gets the success message shown after login
        String message = loginPage.getFlashMessage();

        // This prints the message to the console
        System.out.println(message);

        // This verifies that the login success message is displayed
        Assert.assertTrue(message.contains("You logged into a secure area!"));
    }
}
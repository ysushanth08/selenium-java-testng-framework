package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.LoginPage;

public class InvalidLoginTest extends BaseTest {

    @Test
    public void invalidLoginTest() {

        // This creates a page object for the login page
        LoginPage loginPage = new LoginPage(driver);

        // This opens the login page
        loginPage.openLoginPage();

        // This logs in using invalid credentials
        loginPage.login("wrongUser", "wrongPassword");

        // This gets the error message shown after invalid login
        String message = loginPage.getFlashMessage();

        // This prints the message to the console
        System.out.println(message);

        // This verifies that the invalid username message is displayed
        Assert.assertTrue(message.contains("Your username is invalid!"));
    }
}
package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.LoginPage;

public class LogoutTest extends BaseTest {

    @Test
    public void logoutTest() {

        // This creates a page object for login page
        LoginPage loginPage = new LoginPage(driver);

        // This opens the login page
        loginPage.openLoginPage();

        // This logs in with valid credentials
        loginPage.login("tomsmith", "SuperSecretPassword!");

        // This clicks the logout button after successful login
        loginPage.clickLogoutButton();

        // This gets the flash message after logout
        String message = loginPage.getFlashMessage();

        // This prints the logout message to the console
        System.out.println(message);

        // This verifies the logout success message
        Assert.assertTrue(message.contains("You logged out of the secure area!"));
    }
}
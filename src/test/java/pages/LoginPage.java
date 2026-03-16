package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import utils.WaitUtils;
import utils.ConfigReader;

public class LoginPage {

    // This stores the driver passed from test class
    WebDriver driver;

    // These are locators for all page elements used on the login page
    By usernameField = By.id("username");
    By passwordField = By.id("password");
    By loginButton = By.cssSelector("button[type='submit']");
    By flashMessage = By.id("flash");
    By logoutButton = By.cssSelector("a.button.secondary.radius");

    // This constructor receives the browser driver from the test class
    public LoginPage(WebDriver driver) {
        this.driver = driver;
    }

    // This opens the login page URL
    public void openLoginPage() {
        driver.get(ConfigReader.getProperty("baseUrl"));
    }

    // This enters the username into the username field
    public void enterUsername(String username) {
        WaitUtils.waitForVisible(driver, usernameField).sendKeys(username);
    }

    // This enters the password into the password field
    public void enterPassword(String password) {
        WaitUtils.waitForVisible(driver, passwordField).sendKeys(password);
    }

    // This clicks the login button
    public void clickLoginButton() {
        WaitUtils.waitForClickable(driver, loginButton).click();
    }

    // This performs the complete login flow
    public void login(String username, String password) {
        enterUsername(username);
        enterPassword(password);
        clickLoginButton();
    }

    // This returns the flash message text after login or failed login
    public String getFlashMessage() {
        return WaitUtils.waitForVisible(driver, flashMessage).getText();
    }

    // This clicks the logout button after successful login
    public void clickLogoutButton() {
        WaitUtils.waitForClickable(driver, logoutButton).click();
    }
}
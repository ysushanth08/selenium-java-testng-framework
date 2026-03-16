package utils;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;

public class ScreenshotUtils {

    public static void captureScreenshot(WebDriver driver, String testName) {

        // This takes a screenshot from the current browser window
        File sourceFile = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);

        // This creates the destination file path inside screenshots folder
        File destinationFile = new File("screenshots/" + testName + ".png");

        // This creates the screenshots folder if it does not already exist
        destinationFile.getParentFile().mkdirs();

        try {
            // This copies the screenshot file to the destination location
            Files.copy(sourceFile.toPath(), destinationFile.toPath(), StandardCopyOption.REPLACE_EXISTING);

            // This prints the location of the saved screenshot
            System.out.println("Screenshot saved: " + destinationFile.getAbsolutePath());
        } catch (IOException e) {
            // This prints an error message if screenshot saving fails
            System.out.println("Failed to save screenshot: " + e.getMessage());
        }
    }
}
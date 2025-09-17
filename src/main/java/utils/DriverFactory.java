package utils;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class DriverFactory {
    private static WebDriver driver;

    public static WebDriver initDriver() {
        WebDriverManager.chromedriver().setup(); // Auto downloads driver
        driver = new ChromeDriver();             // Opens Chrome
        driver.manage().window().maximize();     // Full screen
        return driver;
    }

    public static void quitDriver() {
        if (driver != null) {
            driver.quit();  // Closes browser
        }
    }
}

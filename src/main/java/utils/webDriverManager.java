package utils;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import java.util.HashMap;
import java.util.Map;

public class webDriverManager {

    public static WebDriver setupDriver() {
        //Web driver Setup
        WebDriverManager.chromedriver().setup();

        //Add Browser Options
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--set-maximized");
        // Create a Map to store preferences
        Map<String, Object> chromePrefs = new HashMap<>();

        // Add the preference
        chromePrefs.put("profile.password_manager_leak_detection", false);

        // Set the experimental option using the preferences map
        options.setExperimentalOption("prefs", chromePrefs);

        //Webdriver Initialization
        WebDriver driver = new ChromeDriver(options);

        return driver;

    }
}

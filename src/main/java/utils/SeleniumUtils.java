package utils;

import org.openqa.selenium.Alert;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class SeleniumUtils {

    private static final int DEFAULT_TIMEOUT = 30;// seconds


    // Explicit wait until element is visible
    public static void waitForVisibility(WebDriver driver, WebElement element) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(DEFAULT_TIMEOUT));
        wait.until(ExpectedConditions.visibilityOf(element));
    }

    // Explicit wait until element is clickable
    public static void waitForClickability(WebDriver driver, WebElement element) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(DEFAULT_TIMEOUT));
        wait.until(ExpectedConditions.elementToBeClickable(element));
    }

    // Scroll element into view
    public static void scrollIntoView(WebDriver driver, WebElement element) {
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", element);
    }

    // Scroll and click
    public static void scrollAndClick(WebDriver driver, WebElement element) {
        scrollIntoView(driver, element);
        waitForClickability(driver, element);
        element.click();
    }


    // JS click (when normal click fails)
    public static void jsClick(WebDriver driver, WebElement element) {
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", element);
    }

    public static String getcurrentURL(WebDriver driver) {
        waitPagetoLoad(driver);
        String currentURL = driver.getCurrentUrl();
        return currentURL;

    }

    public static String getElementText(WebDriver driver, WebElement element) {
        waitForVisibility(driver, element);
        String elementText = element.getText();
        return elementText;
    }

    public static void handleSimpleAlert(WebDriver driver) {

        try {
            Alert alert = driver.switchTo().alert();
            alert.accept();
            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));


        } catch (Exception e) {
            System.out.println("Alert is not present");

        }
    }

    public static void waitPagetoLoad(WebDriver driver) {
        driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(DEFAULT_TIMEOUT));

    }


}

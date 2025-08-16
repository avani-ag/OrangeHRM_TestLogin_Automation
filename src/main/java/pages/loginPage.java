package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import utils.SeleniumUtils;
import utils.configReader;

/**
 * Page Object Model for OrangeHRM Login Page
 */
public class loginPage {

    WebDriver driver;

    public loginPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    @FindBy(name = "username")
    private WebElement usernameInput;

    @FindBy(name = "password")
    private WebElement passwordInput;

    @FindBy(xpath = "//button[@type='submit']")
    private WebElement loginButton;

    @FindBy(xpath = "//div[@class=\"oxd-alert oxd-alert--error\" and @role=\"alert\"]")
    private WebElement errorMessage;

    @FindBy(xpath = "(//input[@name='username']/following::span)[1]")
    private WebElement userName_error;

    @FindBy(xpath = "//input[@name='password']/following::span")
    private WebElement password_error;


    public void OpenLoginPage()
    {
        String BaseURL = (String) configReader.GetProperty("loginPage_url");
        driver.get(BaseURL);


    }

    public void enterUsername(String username) {
        SeleniumUtils.waitForVisibility(driver, usernameInput);
        usernameInput.sendKeys(username);
    }

    public void enterPassword(String password) {
        SeleniumUtils.waitForVisibility(driver, passwordInput);
        passwordInput.sendKeys(password);
    }

    public void clickLogin() {
        SeleniumUtils.waitForVisibility(driver, loginButton);
        loginButton.click();
    }

    public String getErrorMessage() {
        try {
            SeleniumUtils.waitForVisibility(driver, errorMessage);
            return errorMessage.getText();
        } catch (Exception e) {
            return "";
        }
    }



    public String getUsernameRequiredMsg() {
        SeleniumUtils.waitForVisibility(driver, userName_error);
        return userName_error.getText();
    }

    public String getPasswordRequiredMsg() {
        SeleniumUtils.waitForVisibility(driver, password_error);
        return password_error.getText();

    }
}

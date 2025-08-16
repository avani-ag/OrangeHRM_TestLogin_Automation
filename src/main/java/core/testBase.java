package core;

import org.openqa.selenium.WebDriver;
import org.testng.ITestResult;
import org.testng.annotations.*;
import pages.dashboardPage;
import utils.SeleniumUtils;
import utils.SoftAssertionUtil;
import utils.configReader;
import utils.webDriverManager;

import java.util.Arrays;

import pages.loginPage;

public class testBase {

    public static WebDriver driver;
    protected SoftAssertionUtil assertObj;


    @BeforeMethod()
    public void setUpAndLogin(ITestResult result) {
        driver = webDriverManager.setupDriver();
        driver.manage().window().maximize();
        assertObj = SoftAssertionUtil.getClassObj();

    }


    @AfterMethod()
    public void tearDownafterMethod() {
        assertObj.assertAll();
        System.out.println("Driver Quit");
        driver.quit();


    }


}

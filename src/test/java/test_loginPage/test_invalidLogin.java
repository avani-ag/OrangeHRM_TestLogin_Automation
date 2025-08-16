package test_loginPage;

import core.testBase;
import org.testng.annotations.Test;
import org.testng.annotations.DataProvider;
import pages.loginPage;
import utils.SeleniumUtils;
import utils.dataProviderUtils;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;


/**
 * Test class for invalid login scenarios
 */
public class test_invalidLogin extends testBase {

    @DataProvider(name = "invalidLoginData")
    public Object[][] getInvalidLoginData() {

        List<String> cols = new ArrayList<>();
        cols.add("username");
        cols.add("password");
        cols.add("error");

        return dataProviderUtils.getData("resources/loginTestData.json", "invalidLogins", cols);
    }

    @Test(dataProvider = "invalidLoginData", description = "Verify invalid login shows correct error message")
    public void testInvalidLogin(String username, String password, String expectedError) {
        loginPage login = new loginPage(driver);

        login.OpenLoginPage();
        login.enterUsername(username);
        login.enterPassword(password);
        login.clickLogin();

        SeleniumUtils.waitPagetoLoad(driver);

        String actualError = login.getErrorMessage();

        assertObj.assertTrue(actualError.contains(expectedError),
                "Expected error: " + expectedError + " but found: " + actualError);
    }


    @Test(description = "Click login without entering data and assert required messages")
    public void testEmptyLogin() {

        // Initialize page object
        loginPage login = new loginPage(driver);

        login.OpenLoginPage();

        //Login directly
        login.clickLogin();

        //wait for 5 seconds
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));

        // Assert "Required" message for username
        String usernameMsg = login.getUsernameRequiredMsg();
        assertObj.assertEquals(usernameMsg, "Required", "Username required message mismatch");

        // Assert "Required" message for password
        String passwordMsg = login.getPasswordRequiredMsg();
        assertObj.assertEquals(passwordMsg, "Required", "Password required message mismatch");

    }

}

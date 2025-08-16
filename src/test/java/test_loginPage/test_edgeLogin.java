package test_loginPage;

import core.testBase;
import org.testng.annotations.Test;
import org.testng.annotations.DataProvider;
import pages.loginPage;
import utils.SeleniumUtils;
import utils.dataProviderUtils;

import java.util.ArrayList;
import java.util.List;


/**
 * Test class for edge case login scenarios
 */
public class test_edgeLogin extends testBase {

    @DataProvider(name = "edgeLoginData")
    public Object[][] getEdgeLoginData() {

        List<String> cols = new ArrayList<>();
        cols.add("username");
        cols.add("password");
        cols.add("error");

        return dataProviderUtils.getData("resources/loginTestData.json", "edgeLogins", cols);
    }

    @Test(dataProvider = "edgeLoginData", description = "Verify edge case login scenarios show correct error message")
    public void testEdgeLogin(String username, String password, String expectedError) {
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
}

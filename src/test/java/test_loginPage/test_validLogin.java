package test_loginPage;

import core.testBase;
import org.testng.annotations.Test;
import org.testng.annotations.DataProvider;
import pages.loginPage;
import pages.dashboardPage;
import utils.SeleniumUtils;
import utils.dataProviderUtils;

import java.util.ArrayList;
import java.util.List;

/**
 * Test class for valid login scenarios
 */
public class test_validLogin extends testBase {

    @DataProvider(name = "validLoginData")
    public Object[][] getValidLoginData() {

        List<String> cols = new ArrayList<>();
        cols.add("username");
        cols.add("password");


        return dataProviderUtils.getData("resources/loginTestData.json", "validLogins", cols);
    }

    @Test(dataProvider = "validLoginData", description = "Verify valid login redirects to Dashboard")

    public void testValidLogin(String username, String password) {
        loginPage login = new loginPage(driver);
        System.out.println(username);
        System.out.println(password);
        login.OpenLoginPage();
        login.enterUsername(username);
        login.enterPassword(password);
        login.clickLogin();

        SeleniumUtils.waitPagetoLoad(driver);

        dashboardPage dashboard = new dashboardPage(driver);
        assertObj.assertTrue(dashboard.isDashboardDisplayed(),
                "Dashboard should be displayed for valid login: " + username);
    }
}

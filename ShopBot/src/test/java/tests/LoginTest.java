package tests;

import base.BaseTest;
import data.LoginData;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.LoginPage;

public class LoginTest extends BaseTest {

    @Test(dataProvider = "loginData",
            dataProviderClass = LoginData.class)

    public void loginValidation(
            String username,
            String password) {

        LoginPage loginPage =
                new LoginPage(driver);

        loginPage.login(username, password);

        if (username.equals("standard_user")) {

            Assert.assertTrue(
                    driver.getCurrentUrl()
                            .contains("inventory"));

        } else {

            Assert.assertTrue(
                    loginPage.getErrorMessage()
                            .contains("Epic sadface"));
        }
    }
}
package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.LoginPage;

public class ProblemUserTest extends BaseTest {

    @Test
    public void verifyProblemUserLogin() {

        LoginPage loginPage =
                new LoginPage(driver);

        loginPage.login(
                "problem_user",
                "secret_sauce");

        Assert.assertTrue(
                driver.getCurrentUrl()
                        .contains("inventory"));
    }
}
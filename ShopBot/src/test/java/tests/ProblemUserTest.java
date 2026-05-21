package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.LoginPage;
import pages.ProductsPage;

public class ProblemUserTest extends BaseTest {

    @Test
    public void verifyProblemUserBehavior() {

        LoginPage loginPage =
                new LoginPage(driver);

        loginPage.login(
                "problem_user",
                "secret_sauce");

        ProductsPage productsPage =
                new ProductsPage(driver);

        Assert.assertTrue(
                productsPage.isProductPageDisplayed());
    }
}
package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.*;

public class CheckoutTest extends BaseTest {

    @Test
    public void completeCheckoutTest() {

        LoginPage loginPage =
                new LoginPage(driver);

        loginPage.login(
                "standard_user",
                "secret_sauce");

        ProductsPage productsPage =
                new ProductsPage(driver);

        productsPage.addFirstProduct();

        driver.navigate().to(
                "https://www.saucedemo.com/cart.html");

        CartPage cartPage =
                new CartPage(driver);

        cartPage.clickCheckout();

        CheckoutPage checkoutPage =
                new CheckoutPage(driver);

        checkoutPage.enterCheckoutInfo(
                "John",
                "David",
                "600001");

        CheckoutOverviewPage overviewPage =
                new CheckoutOverviewPage(driver);

        overviewPage.finishOrder();

        Assert.assertEquals(
                overviewPage.getConfirmationMessage(),
                "Thank you for your order!");
    }
}
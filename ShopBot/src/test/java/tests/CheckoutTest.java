package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.*;
import org.openqa.selenium.TimeoutException.*;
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

        productsPage.addBikeLightToCart();

        productsPage.clickCart();

        CartPage cartPage =
                new CartPage(driver);

        cartPage.clickCheckout();

        CheckoutPage checkoutPage =
                new CheckoutPage(driver);

        checkoutPage.enterCheckoutInfo(
                "John",
                "David",
                "600001");

        CheckoutCompletePage completePage =
                new CheckoutCompletePage(driver);

        completePage.finishOrder();

        Assert.assertEquals(
                completePage.getConfirmationMessage(),
                "Thank you for your order!");
    }
}
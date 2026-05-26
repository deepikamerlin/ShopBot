package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.*;
import utils.RetryAnalyzer;

public class CheckoutTest extends BaseTest {

    @Test(retryAnalyzer = RetryAnalyzer.class)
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

        System.out.println("URL after cart click = "
                + driver.getCurrentUrl());

        CartPage cartPage =
                new CartPage(driver);

        System.out.println("Product visible = "
                + cartPage.isProductDisplayed());

        cartPage.clickCheckout();

        CheckoutPage checkoutPage =
                new CheckoutPage(driver);

        checkoutPage.enterCheckoutInfo(
                "John",
                "David",
                "600001");

        System.out.println("After Continue = "
                + driver.getCurrentUrl());

        CheckoutCompletePage completePage =
                new CheckoutCompletePage(driver);

        completePage.finishOrder();

        System.out.println("After Finish = "
                + driver.getCurrentUrl());

        Assert.assertEquals(
                completePage.getConfirmationMessage(),
                "Thank you for your order!");
    }
}
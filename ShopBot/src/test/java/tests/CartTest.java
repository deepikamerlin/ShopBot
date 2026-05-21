package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.CartPage;
import pages.LoginPage;
import pages.ProductsPage;

public class CartTest extends BaseTest {

    @Test
    public void verifyCartCountOne() {

        LoginPage loginPage =
                new LoginPage(driver);

        loginPage.login(
                "standard_user",
                "secret_sauce");

        ProductsPage productsPage =
                new ProductsPage(driver);

        productsPage.addBikeLightToCart();

        Assert.assertEquals(
                productsPage.getCartCount(),
                "1");
    }

    @Test
    public void verifyCartCountTwo() {

        LoginPage loginPage =
                new LoginPage(driver);

        loginPage.login(
                "standard_user",
                "secret_sauce");

        ProductsPage productsPage =
                new ProductsPage(driver);

        productsPage.addBikeLightToCart();
        productsPage.addBackpackToCart();

        Assert.assertEquals(
                productsPage.getCartCount(),
                "2");

        CartPage cartPage = new CartPage(driver);

        Assert.assertTrue(cartPage.isProductDisplayed());
        cartPage.removeProduct();
        cartPage.isProductDisplayed();
    }
}
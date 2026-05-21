package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.LoginPage;
import pages.ProductsPage;

public class ProductTest extends BaseTest {

    @Test
    public void verifyProductListing() {

        LoginPage loginPage =
                new LoginPage(driver);

        loginPage.login(
                "standard_user",
                "secret_sauce");

        ProductsPage productsPage =
                new ProductsPage(driver);

        Assert.assertTrue(
                productsPage.isProductPageDisplayed());
    }

    @Test
    public void verifySortingAToZ() {

        LoginPage loginPage =
                new LoginPage(driver);

        loginPage.login(
                "standard_user",
                "secret_sauce");

        ProductsPage productsPage =
                new ProductsPage(driver);

        productsPage.sortByVisibleText(
                "Name (A to Z)");

        Assert.assertEquals(
                productsPage.getFirstProductName(),
                "Sauce Labs Backpack");
    }
}
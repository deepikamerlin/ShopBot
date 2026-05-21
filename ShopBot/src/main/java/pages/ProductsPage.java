package pages;

import base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.Select;

public class ProductsPage extends BasePage {

    By productTitle = By.className("title");

    By addBikeLight =
            By.id("add-to-cart-sauce-labs-bike-light");

    By addBackpack =
            By.id("add-to-cart-sauce-labs-backpack");

    By cartBadge =
            By.className("shopping_cart_badge");

    By cartIcon =
            By.className("shopping_cart_link");

    By sortDropdown =
            By.className("product_sort_container");

    By firstProduct =
            By.className("inventory_item_name");

    public ProductsPage(WebDriver driver) {
        super(driver);
    }
    public boolean isProductPageDisplayed() {
        return isDisplayed(productTitle);
    }
    public void addBikeLightToCart() {
        click(addBikeLight);
    }
    public void addBackpackToCart() {
        click(addBackpack);
    }
    public String getCartCount() {
        return getText(cartBadge);
    }
    public void clickCart() {
        click(cartIcon);
    }
    public void sortByVisibleText(String text) {
        Select select = new Select(driver.findElement(sortDropdown));
        select.selectByVisibleText(text);
    }
    public String getFirstProductName() {
        return getText(firstProduct);
    }
}
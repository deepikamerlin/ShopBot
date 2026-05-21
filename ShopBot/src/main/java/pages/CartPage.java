package pages;

import base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CartPage extends BasePage {

    By checkoutBtn = By.id("checkout");
    By removeBtn = By.id("remove-sauce-labs-bike-light");
    By cartItem = By.className("inventory_item_name");
    public CartPage(WebDriver driver) {
        super(driver);
    }
    public void clickCheckout() {
        click(checkoutBtn);
    }
    public void removeProduct() {
        click(removeBtn);
    }
    public boolean isProductDisplayed() {
        return isDisplayed(cartItem);
    }
}
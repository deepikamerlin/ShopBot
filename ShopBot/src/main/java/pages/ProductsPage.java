package pages;

import base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class ProductsPage extends BasePage {

    By firstAddCartBtn =
            By.xpath("(//button[contains(text(),'Add to cart')])[1]");

    By cartBadge = By.className("shopping_cart_badge");

    By sortDropdown = By.className("product_sort_container");

    public ProductsPage(WebDriver driver) {
        super(driver);
    }

    public void addFirstProduct() {
        click(firstAddCartBtn);
    }

    public String getCartCount() {
        return getText(cartBadge);
    }
}
package pages;

import base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CheckoutPage extends BasePage {

    By firstName = By.id("first-name");
    By lastName = By.id("last-name");
    By zipCode = By.id("postal-code");
    By continueBtn = By.id("continue");
    public CheckoutPage(WebDriver driver) {
        super(driver);
    }
    public void enterCheckoutInfo(String firstNameValue, String lastNameValue, String zipCodeValue) {
        type(firstName, firstNameValue);
        type(lastName, lastNameValue);
        type(zipCode, zipCodeValue);
        click(continueBtn);
    }
}
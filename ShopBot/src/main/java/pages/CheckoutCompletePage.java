package pages;

import base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CheckoutCompletePage extends BasePage {
    By finishBtn = By.id("finish");
    By confirmationMsg = By.className("complete-header");
    public CheckoutCompletePage(WebDriver driver) {
        super(driver);
    }
    public void finishOrder() {
        click(finishBtn);
    }
    public String getConfirmationMessage() {
        return getText(confirmationMsg);
    }
}
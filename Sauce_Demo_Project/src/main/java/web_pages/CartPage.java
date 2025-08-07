package web_pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.*;

public class CartPage {
    WebDriver driver;

    @FindBy(id = "checkout") WebElement checkoutButton;

    public CartPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    public void proceedToCheckout() {
        checkoutButton.click();
    }
}
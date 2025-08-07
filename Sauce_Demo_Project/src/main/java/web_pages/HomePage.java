package web_pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.*;

public class HomePage {
    WebDriver driver;

    @FindBy(className = "inventory_item") WebElement firstProduct;
    @FindBy(className = "btn_inventory") WebElement addToCartBtn;
    
    @FindBy(xpath = "(//button[contains(@class, 'btn_inventory')])[4]")
    WebElement secondAddToCartBtn;
    
    @FindBy(xpath = "(//button[contains(@class, 'btn_inventory')])[5]")
    WebElement thirdAddToCartBtn;
    
    @FindBy(className = "shopping_cart_link") WebElement cartIcon;

    public HomePage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    public void addFirstProductToCart() {
        addToCartBtn.click();
    }

    public void addSecondProductToCart() {
    	secondAddToCartBtn.click();
    }
    
    public void addThirdProductToCart() {
    	thirdAddToCartBtn.click();
    }
    
    public void goToCart() {
        cartIcon.click();
    }
}
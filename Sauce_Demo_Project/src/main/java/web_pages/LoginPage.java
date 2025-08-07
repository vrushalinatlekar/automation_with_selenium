package web_pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.*;

public class LoginPage {
    WebDriver driver;

    @FindBy(id = "user-name") WebElement username;
    @FindBy(id = "password") WebElement password;
    @FindBy(id = "login-button") WebElement loginButton;
    @FindBy(css = "[data-test='error']") WebElement errorMsg;
    
    public LoginPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    public void login(String user, String pass) throws Exception {
        username.sendKeys(user);
        password.sendKeys(pass);
        loginButton.click();
    }

    public boolean isErrorVisible() {
        return errorMsg.isDisplayed();
    } 
    
    public String ErrorText() {
        return errorMsg.getText();
    }
}
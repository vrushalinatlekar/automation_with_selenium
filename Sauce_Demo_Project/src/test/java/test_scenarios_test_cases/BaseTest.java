package test_scenarios_test_cases;

import java.util.HashMap;
import java.util.Map;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.*;

public class BaseTest {
    public WebDriver driver;

    @BeforeMethod
    public void setup() {
		 ChromeOptions options = new ChromeOptions();
		
		 // Disable password manager popup
		 Map<String, Object> prefs = new HashMap<>();
		 prefs.put("credentials_enable_service", false);
		 prefs.put("profile.password_manager_enabled", false);
		 options.setExperimentalOption("prefs", prefs);
		
		 options.addArguments("--disable-notifications");
		 options.addArguments("--disable-save-password-bubble");
		 options.addArguments("--disable-infobars");
		 options.addArguments("--start-maximized");
         
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.saucedemo.com/");
    }

    @AfterMethod
    public void teardown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
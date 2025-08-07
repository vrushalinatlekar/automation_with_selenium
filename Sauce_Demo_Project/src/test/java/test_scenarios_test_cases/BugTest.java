package test_scenarios_test_cases;

import org.testng.annotations.Test;
import web_pages.LoginPage;
import utilities.ScreenshotUtilities;

public class BugTest extends BaseTest {

    @Test
    public void lockedOutUserBugTest() throws Exception {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login("locked_out_user", "secret_sauce");

        // Check for error message visibility
        if (loginPage.isErrorVisible()) {
            // Bug found – capture screenshot
        	String errorText = loginPage.ErrorText();
        	System.out.println(errorText);
        	ScreenshotUtilities.takeScreenshot(driver, "locked_out_user_bug.png");
        }
    }
}

package test_scenarios_test_cases;

import org.testng.annotations.*;
import web_pages.*;
import utilities.ExcelUtilities;

public class E2ETest extends BaseTest {

    @Test(dataProvider = "checkoutData")
    public void fullFlowTest(String username, String password, String firstName, String lastName, String postalCode) throws Exception {
        LoginPage login = new LoginPage(driver);
        login.login(username, password);

        HomePage home = new HomePage(driver);
        home.addFirstProductToCart();
        home.goToCart();

        CartPage cart = new CartPage(driver);
        cart.proceedToCheckout();

        CheckoutPage checkout = new CheckoutPage(driver);
        checkout.fillDetails(firstName, lastName, postalCode);
        checkout.finishOrder();
    }

    @DataProvider(name = "checkoutData")
    public Object[][] getCheckoutData() throws Exception {
    	
    	ExcelUtilities excel = new ExcelUtilities("testdata/testingdata.xls", "Sheet1");

        String username = excel.getCellData(1, 0);
        String password = excel.getCellData(1, 1);

        String firstName = "John";
        String lastName = "Doe";
        String postalCode = "12345";

        return new Object[][] {
            { username, password, firstName, lastName, postalCode }
        };
    }
}
import com.example.ecommerce_junit_demo.pages.*;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertTrue;

@DisplayName("Chức năng Checkout")
public class CheckoutTest extends BaseTest {

    @Test
    @DisplayName("Thanh toán thành công")
    void testCheckoutSuccess() {

        // Login
        LoginPage loginPage = new LoginPage(driver);
        loginPage.open(BASE_URL);
        slowDown();

        loginPage.login("standard_user", "secret_sauce");
        slowDown();

        // Add product
        InventoryPage inventoryPage = new InventoryPage(driver);
        inventoryPage.addProductToCart();
        slowDown();

        inventoryPage.goToCart();
        slowDown();

        // Cart
        CartPage cartPage = new CartPage(driver);
        cartPage.clickCheckout();
        slowDown();

        // Checkout
        CheckoutPage checkoutPage = new CheckoutPage(driver);

        checkoutPage.enterCustomerInfo(
                "Nguyen",
                "Van A",
                "700000"
        );
        slowDown();

        checkoutPage.clickContinue();
        slowDown();

        checkoutPage.clickFinish();
        slowDown();

        // Verify
        assertTrue(
                checkoutPage.isCheckoutComplete(),
                "Thanh toán phải thành công"
        );
    }
}

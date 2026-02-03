package tests;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import pages.CartPage;
import pages.CheckoutPage;
import pages.InventoryPage;
import pages.LoginPage;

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

    @Test
    @DisplayName("Checkout thất bại khi thiếu Postal Code")
    void testCheckoutMissingInfo() {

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

        // Thiếu Postal Code
        checkoutPage.enterCustomerInfo(
                "Nguyen",
                "Van A",
                ""
        );
        slowDown();

        checkoutPage.clickContinue();
        slowDown();

        // Verify lỗi
        assertTrue(
                checkoutPage.isErrorDisplayed(),
                "Phải hiển thị lỗi khi thiếu thông tin"
        );
    }

    @Test
    @DisplayName("Hủy checkout thành công")
    void testCancelCheckout() {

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

        CheckoutPage checkoutPage = new CheckoutPage(driver);

        checkoutPage.enterCustomerInfo(
                "Nguyen",
                "Van A",
                "700000"
        );
        slowDown();

        checkoutPage.clickContinue();
        slowDown();

        // Cancel
        checkoutPage.clickCancel();
        slowDown();

        InventoryPage inventoryPage2 = new InventoryPage(driver);

        assertTrue(
                inventoryPage2.isInventoryPageDisplayed(),
                "Phải quay về trang Products"
        );
    }

    @Test
    @DisplayName("Checkout nhiều sản phẩm thành công")
    void testCheckoutMultipleProducts() {

        // Login
        LoginPage loginPage = new LoginPage(driver);
        loginPage.open(BASE_URL);
        slowDown();

        loginPage.login("standard_user", "secret_sauce");
        slowDown();

        InventoryPage inventoryPage = new InventoryPage(driver);

        // Add nhiều sản phẩm
        inventoryPage.addMultipleProducts();
        slowDown();

        inventoryPage.goToCart();
        slowDown();

        CartPage cartPage = new CartPage(driver);
        cartPage.clickCheckout();
        slowDown();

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

        assertTrue(
                checkoutPage.isCheckoutComplete(),
                "Checkout nhiều sản phẩm phải thành công"
        );
    }
}

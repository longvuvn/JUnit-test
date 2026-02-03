import com.example.ecommerce_junit_demo.pages.CartPage;
import com.example.ecommerce_junit_demo.pages.InventoryPage;
import com.example.ecommerce_junit_demo.pages.LoginPage;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;


@DisplayName("Chức năng 2: Thêm sản phẩm vào giỏ hàng")
public class AddToCartTest extends BaseTest{
    @Test
    @DisplayName("Thêm 1 sản phẩm vào giỏ hàng")
    void testAddOneProductToCart() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.open(BASE_URL);
        slowDown();
        loginPage.login("standard_user", "secret_sauce");
        slowDown();

        InventoryPage inventoryPage = new InventoryPage(driver);
        inventoryPage.addFirstProductToCart();

        assertEquals(1, inventoryPage.getCartItemCount(),
                "Giỏ hàng phải có 1 sản phẩm");
        slowDown();
    }

    @Test
    @DisplayName("Thêm nhiều sản phẩm vào giỏ hàng")
    void testAddMultipleProductsToCart() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.open(BASE_URL);
        slowDown();
        loginPage.login("standard_user", "secret_sauce");
        slowDown();

        InventoryPage inventoryPage = new InventoryPage(driver);

        // Thêm 3 sản phẩm
        inventoryPage.addProductToCartByName("Sauce Labs Backpack");
        slowDown();
        inventoryPage.addProductToCartByName("Sauce Labs Bike Light");
        slowDown();
        inventoryPage.addProductToCartByName("Sauce Labs Bolt T-Shirt");
        slowDown();

        assertEquals(3, inventoryPage.getCartItemCount(),
                "Giỏ hàng phải có 3 sản phẩm");
        slowDown();
    }

    @Test
    @DisplayName("Kiểm tra sản phẩm trong giỏ hàng")
    void testVerifyProductInCart() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.open(BASE_URL);
        loginPage.login("standard_user", "secret_sauce");
        slowDown();

        InventoryPage inventoryPage = new InventoryPage(driver);
        String productName = "Sauce Labs Backpack";
        slowDown();

        inventoryPage.addProductToCartByName(productName);
        slowDown();
        inventoryPage.goToCart();
        slowDown();

        CartPage cartPage = new CartPage(driver);
        assertTrue(cartPage.isProductInCart(productName),
                "Sản phẩm '" + productName + "' phải có trong giỏ hàng");
        slowDown();
    }

    @Test
    @DisplayName("Xóa sản phẩm khỏi giỏ hàng")
    void testRemoveProductFromCart() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.open(BASE_URL);
        loginPage.login("standard_user", "secret_sauce");
        slowDown();

        InventoryPage inventoryPage = new InventoryPage(driver);
        inventoryPage.addFirstProductToCart();
        slowDown();
        inventoryPage.goToCart();
        slowDown();

        CartPage cartPage = new CartPage(driver);
        assertEquals(1, cartPage.getCartItemCount(), "Giỏ phải có 1 sản phẩm");
        slowDown();

        String productName = cartPage.getCartItemNames().get(0);
        slowDown();
        cartPage.removeItemByName(productName);
        assertEquals(0, cartPage.getCartItemCount(), "Giỏ phải rỗng sau khi xóa");
        slowDown();
    }
}

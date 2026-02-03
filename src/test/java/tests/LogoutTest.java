package tests;

import pages.InventoryPage;
import pages.LoginPage;
import pages.LogoutPage;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertTrue;

@DisplayName("Chức năng 5: Đăng xuất")
public class LogoutTest extends BaseTest {

    @Test
    @DisplayName("Đăng xuất thành công sau khi đăng nhập")
    void testLogoutSuccessfully() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.open(BASE_URL);
        slowDown();
        loginPage.login("standard_user", "secret_sauce");
        slowDown();
        InventoryPage inventoryPage = new InventoryPage(driver);
        assertTrue(inventoryPage.isInventoryPageDisplayed(),
                "Phải hiển thị trang Products sau khi đăng nhập");
        slowDown();
        LogoutPage logoutPage = new LogoutPage(driver , this::slowDown);
        logoutPage.logout();
        slowDown();
        assertTrue(loginPage.isLoginButtonDisplayed(),
                "Sau khi logout phải quay về trang Login");
        slowDown();
    }

    @Test
    @DisplayName("Logout thất bại nếu vẫn truy cập được trang Products")
    void testLogoutSessionCleared() {

        LoginPage loginPage = new LoginPage(driver);
        InventoryPage inventoryPage = new InventoryPage(driver);
        LogoutPage logoutPage = new LogoutPage(driver, this::slowDown);

        // Login
        loginPage.open(BASE_URL);
        loginPage.login("standard_user", "secret_sauce");
        slowDown();
        assertTrue(inventoryPage.isInventoryPageDisplayed(),
                "Phải vào được trang Products");
        slowDown();
        logoutPage.logout();
        slowDown();
        driver.get("https://www.saucedemo.com/inventory.html");
        slowDown();
        assertTrue(loginPage.isLoginButtonDisplayed(),
                "Không được truy cập Products sau logout");
    }
}

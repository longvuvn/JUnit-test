import com.example.ecommerce_junit_demo.pages.InventoryPage;
import com.example.ecommerce_junit_demo.pages.LoginPage;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertTrue;


@DisplayName("Chức năng 1: Đăng nhập")
public class LoginTest extends BaseTest{
    @Test
    @DisplayName("Đăng nhập thành công với tài khoản hợp lệ")
    void testLoginSuccess() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.open(BASE_URL);
        slowDown();


        loginPage.login("standard_user", "secret_sauce");
        slowDown();

        assertTrue(loginPage.isLoginSuccessful(),
                "Đăng nhập thành công phải chuyển đến trang sản phẩm");

        slowDown();

        InventoryPage inventoryPage = new InventoryPage(driver);
        assertTrue(inventoryPage.isInventoryPageDisplayed(),
                "Trang Products phải hiển thị sau khi đăng nhập");
        slowDown();
    }

    @Test
    @DisplayName("Đăng nhập thất bại - Tài khoản bị khóa")
    void testLoginLockedUser() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.open(BASE_URL);
        slowDown();
        loginPage.login("locked_out_user", "secret_sauce");
        slowDown();

        assertTrue(loginPage.isErrorMessageDisplayed(),
                "Phải hiển thị thông báo lỗi");
        slowDown();
        assertTrue(loginPage.getErrorMessage().contains("locked out"),
                "Thông báo phải chứa 'locked out'");
        slowDown();
    }

    @Test
    @DisplayName("Đăng nhập thất bại - Sai mật khẩu")
    void testLoginInvalidPassword() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.open(BASE_URL);
        slowDown();
        loginPage.login("standard_user", "wrong_password");
        slowDown();

        assertTrue(loginPage.isErrorMessageDisplayed(),
                "Phải hiển thị thông báo lỗi");
        slowDown();
        assertTrue(loginPage.getErrorMessage().contains("do not match"),
                "Thông báo phải chứa 'do not match'");
        slowDown();
    }

    @Test
    @DisplayName("Đăng nhập thất bại - Để trống username")
    void testLoginEmptyUsername() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.open(BASE_URL);
        slowDown();
        loginPage.enterPassword("secret_sauce");
        loginPage.clickLogin();
        slowDown();

        assertTrue(loginPage.isErrorMessageDisplayed(),
                "Phải hiển thị thông báo lỗi");
        slowDown();
        assertTrue(loginPage.getErrorMessage().contains("Username is required"),
                "Thông báo phải chứa 'Username is required'");
        slowDown();
    }
}

import com.example.ecommerce_junit_demo.pages.InventoryPage;
import com.example.ecommerce_junit_demo.pages.LoginPage;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import java.util.List;


import static org.junit.jupiter.api.Assertions.*;


@DisplayName("Chức năng 2: Xem danh sách sản phẩm")
public class GetAllProductsTests extends BaseTest {

    @Test
    @DisplayName("Xem danh sách sản phẩm sau khi đăng nhập")
    void testViewProductList() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.open(BASE_URL);
        loginPage.login("standard_user", "secret_sauce");

        InventoryPage inventoryPage = new InventoryPage(driver);

        // 1. Kiểm tra điều hướng
        assertTrue(driver.getCurrentUrl().contains("inventory.html"),
                "URL phải là trang inventory");

        // 2. Kiểm tra số lượng sản phẩm
        int productCount = inventoryPage.getProductCount();
        assertTrue(productCount > 0,
                "Danh sách sản phẩm không được rỗng");

        // 3. Kiểm tra tên sản phẩm
        List<String> names = inventoryPage.getAllProductNames();
        assertEquals(productCount, names.size(),
                "Số tên sản phẩm phải khớp số lượng sản phẩm");
        assertTrue(names.stream().allMatch(name -> !name.isBlank()),
                "Tên sản phẩm không được rỗng");

        // 4. Kiểm tra giá sản phẩm
        List<Double> prices = inventoryPage.getAllProductPrices();
        assertEquals(productCount, prices.size(),
                "Số giá sản phẩm phải khớp số lượng sản phẩm");
        assertTrue(prices.stream().allMatch(price -> price > 0),
                "Giá sản phẩm phải lớn hơn 0");
    }
}


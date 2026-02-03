import com.example.ecommerce_junit_demo.pages.InventoryPage;
import com.example.ecommerce_junit_demo.pages.LoginPage;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;


@DisplayName("Chức năng 3: Sắp xếp và lọc sản phẩm")
public class SortFilterTests extends BaseTest{
    @Test
    @DisplayName("Sắp xếp sản phẩm theo tên A-Z")
    void testSortProductsByNameAZ() {
        // Login
        LoginPage loginPage = new LoginPage(driver);
        loginPage.open(BASE_URL);
        slowDown();
        loginPage.login("standard_user", "secret_sauce");
        slowDown();
        InventoryPage inventoryPage = new InventoryPage(driver);
        inventoryPage.sortBy("Name (A to Z)");
        slowDown();
        List<String> productNames = inventoryPage.getAllProductNames();
        assertTrue(productNames.size() > 0, "Phải có sản phẩm");
        slowDown();

        // Kiểm tra sản phẩm đầu tiên
        String firstProduct = productNames.get(0);
        assertTrue(firstProduct.startsWith("Sauce Labs Backpack"),
                "Sản phẩm đầu tiên phải là 'Sauce Labs Backpack' khi sort A-Z");
        slowDown();
    }

    @Test
    @DisplayName("Sắp xếp sản phẩm theo tên Z-A")
    void testSortProductsByNameZA() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.open(BASE_URL);
        slowDown();
        loginPage.login("standard_user", "secret_sauce");
        slowDown();
        InventoryPage inventoryPage = new InventoryPage(driver);
        inventoryPage.sortBy("Name (Z to A)");
        slowDown();
        List<String> productNames = inventoryPage.getAllProductNames();
        slowDown();
        String firstProduct = productNames.get(0);
        assertTrue(firstProduct.contains("Test.allTheThings"),
                "Sản phẩm đầu tiên phải bắt đầu bằng T khi sort Z-A");
        slowDown();
    }

    @Test
    @DisplayName("Sắp xếp sản phẩm theo giá thấp đến cao")
    void testSortProductsByPriceLowToHigh() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.open(BASE_URL);
        slowDown();
        loginPage.login("standard_user", "secret_sauce");
        slowDown();
        InventoryPage inventoryPage = new InventoryPage(driver);
        inventoryPage.sortBy("Price (low to high)");
        slowDown();
        List<Double> prices = inventoryPage.getAllProductPrices();
        assertTrue(prices.size() > 1, "Phải có ít nhất 2 sản phẩm");
        slowDown();

        // Kiểm tra giá tăng dần
        for (int i = 0; i < prices.size() - 1; i++) {
            assertTrue(prices.get(i) <= prices.get(i + 1),
                    "Giá phải tăng dần: " + prices.get(i) + " <= " + prices.get(i + 1));
            slowDown();
        }
    }

    @Test
    @DisplayName("Kiểm tra số lượng sản phẩm hiển thị")
    void testProductCount() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.open(BASE_URL);
        slowDown();
        loginPage.login("standard_user", "secret_sauce");
        slowDown();
        InventoryPage inventoryPage = new InventoryPage(driver);
        int count = inventoryPage.getProductCount();
        assertEquals(6, count, "Saucedemo phải có 6 sản phẩm");
        slowDown();
    }
}

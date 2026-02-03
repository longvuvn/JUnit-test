package com.example.ecommerce_junit_demo.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;
import java.util.stream.Collectors;

public class CartPage {
    private final WebDriver driver;
    private final WebDriverWait wait;
    private final By cartItems = By.cssSelector(".cart_item");
    private final By cartItemNames = By.cssSelector(".inventory_item_name");
    private final By checkoutBtn = By.id("checkout");

    public CartPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public int getCartItemCount() {
        List<WebElement> items = driver.findElements(cartItems);
        return items.size();
    }

    public List<String> getCartItemNames() {
        List<WebElement> names = driver.findElements(cartItemNames);
        return names.stream()
                .map(WebElement::getText)
                .collect(Collectors.toList());
    }

    public boolean isProductInCart(String productName) {
        return getCartItemNames().contains(productName);
    }

    public void removeItemByName(String productName) {
        int beforeCount = getCartItemCount();
        List<WebElement> items = driver.findElements(cartItems);
        for (WebElement item : items) {
            String name = item.findElement(cartItemNames).getText();

            if (name.equals(productName)) {
                WebElement removeBtn = item.findElement(
                        By.cssSelector("button[id^='remove']")
                );
                removeBtn.click();
                wait.until(driver ->
                        getCartItemCount() == beforeCount - 1
                );
                return;
            }
        }
        throw new RuntimeException("Không tìm thấy sản phẩm: " + productName);
    }

    // Bấm Checkout
    public void clickCheckout() {
        driver.findElement(checkoutBtn).click();
    }
}
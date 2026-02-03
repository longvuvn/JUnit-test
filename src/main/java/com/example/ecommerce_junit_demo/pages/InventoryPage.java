package com.example.ecommerce_junit_demo.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;
import java.util.stream.Collectors;

public class InventoryPage {

    private final WebDriver driver;
    private final WebDriverWait wait;
    private final By inventoryItems = By.cssSelector(".inventory_item");
    private final By productTitles = By.cssSelector(".inventory_item_name");
    private final By productPrices = By.cssSelector(".inventory_item_price");
    private final By addToCartButtons = By.cssSelector("button[id^='add-to-cart']");
    private final By shoppingCartBadge = By.cssSelector(".shopping_cart_badge");
    private final By shoppingCartLink = By.cssSelector(".shopping_cart_link");
    private final By pageTitle = By.cssSelector(".title");
    private final By sortDropdown = By.cssSelector(".product_sort_container");
    private final By addToCartBtn = By.id("add-to-cart-sauce-labs-backpack");
    private final By cartIcon = By.className("shopping_cart_link");
    private final By backpackBtn = By.id("add-to-cart-sauce-labs-backpack");
    private final By bikeLightBtn = By.id("add-to-cart-sauce-labs-bike-light");
    private final By tshirtBtn = By.id("add-to-cart-sauce-labs-bolt-t-shirt");

    public InventoryPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public boolean isInventoryPageDisplayed() {
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(pageTitle));
            return driver.findElement(pageTitle).getText().equals("Products");
        } catch (Exception e) {
            return false;
        }
    }

    public int getProductCount() {
        List<WebElement> products = driver.findElements(inventoryItems);
        return products.size();
    }


    public List<String> getAllProductNames() {
        List<WebElement> titles = driver.findElements(productTitles);
        return titles.stream()
                .map(WebElement::getText)
                .collect(Collectors.toList());
    }

    public List<Double> getAllProductPrices() {
        List<WebElement> prices = driver.findElements(productPrices);
        return prices.stream()
                .map(el -> el.getText().replace("$", ""))
                .map(Double::parseDouble)
                .collect(Collectors.toList());
    }

    public void sortBy(String option) {
        WebElement dropdown = driver.findElement(sortDropdown);
        Select select = new Select(dropdown);
        select.selectByVisibleText(option);

        // Đợi trang reload sau khi sort
        try {
            Thread.sleep(500);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    public void addFirstProductToCart() {
        WebElement firstAddButton = wait.until(
                ExpectedConditions.elementToBeClickable(addToCartButtons)
        );
        firstAddButton.click();
    }

    public void addProductToCartByName(String productName) {
        List<WebElement> titles = driver.findElements(productTitles);
        for (int i = 0; i < titles.size(); i++) {
            if (titles.get(i).getText().equals(productName)) {
                List<WebElement> buttons = driver.findElements(addToCartButtons);
                buttons.get(i).click();
                break;
            }
        }
    }

    public int getCartItemCount() {
        try {
            String badgeText = driver.findElement(shoppingCartBadge).getText();
            return Integer.parseInt(badgeText);
        } catch (Exception e) {
            return 0;
        }
    }

    public void goToCart() {
        driver.findElement(shoppingCartLink).click();
    }

    // Thêm sản phẩm vào giỏ
    public void addProductToCart() {
        driver.findElement(addToCartBtn).click();
    }

    public void addMultipleProducts() {
        driver.findElement(backpackBtn).click();
        driver.findElement(bikeLightBtn).click();
        driver.findElement(tshirtBtn).click();
    }

}
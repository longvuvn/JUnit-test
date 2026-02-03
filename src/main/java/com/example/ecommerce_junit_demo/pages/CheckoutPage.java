package com.example.ecommerce_junit_demo.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class CheckoutPage {

    private final WebDriver driver;
    private final WebDriverWait wait;

    // Locators
    private final By firstName = By.id("first-name");
    private final By lastName = By.id("last-name");
    private final By postalCode = By.id("postal-code");
    private final By continueBtn = By.id("continue");
    private final By finishBtn = By.id("finish");
    private final By completeHeader = By.className("complete-header");
    private final By errorMsg = By.cssSelector("h3[data-test='error']");
    private final By cancelBtn = By.id("cancel");


    public CheckoutPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    // Nhập thông tin khách hàng
    public void enterCustomerInfo(String fName, String lName, String zip) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(firstName)).sendKeys(fName);
        driver.findElement(lastName).sendKeys(lName);
        driver.findElement(postalCode).sendKeys(zip);
    }

    // Bấm Continue
    public void clickContinue() {
        driver.findElement(continueBtn).click();
    }

    // Bấm Finish
    public void clickFinish() {
        wait.until(ExpectedConditions.elementToBeClickable(finishBtn)).click();
    }

    // Kiểm tra hoàn tất đơn hàng
    public boolean isCheckoutComplete() {
        try {
            return wait.until(ExpectedConditions
                            .visibilityOfElementLocated(completeHeader))
                    .isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public boolean isErrorDisplayed() {
        try {
            return wait.until(
                    ExpectedConditions.visibilityOfElementLocated(errorMsg)
            ).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public void clickCancel() {
        wait.until(
                ExpectedConditions.elementToBeClickable(cancelBtn)
        ).click();
    }

}

package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class LogoutPage {

    private final WebDriverWait wait;
    private final By menuButton = By.id("react-burger-menu-btn");
    private final By logoutButton = By.id("logout_sidebar_link");
    private final Runnable slowDown;

    public LogoutPage(WebDriver driver, Runnable slowDown) {
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(2));
        this.slowDown = slowDown;
    }

    public void logout() {
        wait.until(ExpectedConditions.elementToBeClickable(menuButton)).click();
        slowDown.run();
        wait.until(ExpectedConditions.elementToBeClickable(logoutButton)).click();
        slowDown.run();
    }
}

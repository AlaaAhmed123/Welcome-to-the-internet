package utilities;

import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class WaitUtils {

    private WebDriver driver;
    private WebDriverWait wait;

    public WaitUtils(WebDriver driver) {

        this.driver = driver;
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    // Wait until element is visible
    public WebElement waitForVisibility(By locator) {

        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(locator));
    }

    // Wait until element is clickable
    public WebElement waitForClickable(By locator) {

        return wait.until(
                ExpectedConditions.elementToBeClickable(locator));
    }

    // Wait until element is present
    public WebElement waitForPresence(By locator) {

        return wait.until(
                ExpectedConditions.presenceOfElementLocated(locator));
    }

    // Wait until element disappears
    public boolean waitForInvisibility(By locator) {

        return wait.until(
                ExpectedConditions.invisibilityOfElementLocated(locator));
    }

    // Wait for URL
    public boolean waitForUrlContains(String url) {

        return wait.until(
                ExpectedConditions.urlContains(url));
    }

    // Wait for page title
    public boolean waitForTitleContains(String title) {

        return wait.until(
                ExpectedConditions.titleContains(title));
    }

    // Wait for alert
    public Alert waitForAlert() {

        return wait.until(
                ExpectedConditions.alertIsPresent());
    }

    // Wait for dropdown
    public Select waitForDropdown(By locator) {

        return new Select(waitForVisibility(locator));
    }
}
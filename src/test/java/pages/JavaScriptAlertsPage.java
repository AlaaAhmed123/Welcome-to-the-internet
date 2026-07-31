package pages;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import utilities.WaitUtils;

public class JavaScriptAlertsPage {

    private WebDriver driver;
    private WaitUtils wait;

    public JavaScriptAlertsPage(WebDriver driver) {

        this.driver = driver;
        this.wait = new WaitUtils(driver);
    }

    // Locators
    private By btnJSAlert = By.xpath("//button[text()='Click for JS Alert']");
    private By btnJSConfirm = By.xpath("//button[text()='Click for JS Confirm']");
    private By btnJSPrompt = By.xpath("//button[text()='Click for JS Prompt']");
    private By lblResult = By.id("result");

    // Click Buttons
    public void clickAlertButton() {
        wait.waitForClickable(btnJSAlert).click();
    }

    public void clickConfirmButton() {
        wait.waitForClickable(btnJSConfirm).click();
    }

    public void clickPromptButton() {
        wait.waitForClickable(btnJSPrompt).click();
    }

    // Alert Actions
    public void acceptAlert() {
        Alert alert = wait.waitForAlert();
        alert.accept();
    }

    public void dismissAlert() {
        Alert alert = wait.waitForAlert();
        alert.dismiss();
    }

    public void enterPromptText(String text) {
        Alert alert = wait.waitForAlert();
        alert.sendKeys(text);
        alert.accept();
    }

    // Result
    public String getResultMessage() {
        return wait.waitForVisibility(lblResult).getText();
    }
}
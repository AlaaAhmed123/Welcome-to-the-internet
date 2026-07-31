package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.Select;

import utilities.WaitUtils;

public class DropdownPage {

    private WebDriver driver;
    private WaitUtils wait;

    public DropdownPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WaitUtils(driver);
    }

    // Locators
    private By ddlOptions = By.id("dropdown");

    // Actions
    public void selectOption1() {
        Select select = wait.waitForDropdown(ddlOptions);
        select.selectByVisibleText("Option 1");
    }

    public void selectOption2() {
        Select select = wait.waitForDropdown(ddlOptions);
        select.selectByVisibleText("Option 2");
    }

    public String getSelectedOption() {
        Select select = wait.waitForDropdown(ddlOptions);
        return select.getFirstSelectedOption().getText();
    }
}
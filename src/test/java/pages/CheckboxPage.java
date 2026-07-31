package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import utilities.WaitUtils;

public class CheckboxPage {
    private WebDriver driver;
    private WaitUtils wait;
	public CheckboxPage(WebDriver driver)
	{
		this.driver=driver;
		wait=new WaitUtils(driver);
	}
	// Locators
    private By checkbox1 = By.xpath("//*[@id=\"checkboxes\"]/input[1]");
    private By checkbox2 = By.xpath("//*[@id=\"checkboxes\"]/input[2]");
    // Actions
    public void checkCheckbox1() {

        if (!wait.waitForVisibility(checkbox1).isSelected()) {
            wait.waitForClickable(checkbox1).click();
        }
    }

    public void uncheckCheckbox2() {

        if (wait.waitForVisibility(checkbox2).isSelected()) {
            wait.waitForClickable(checkbox2).click();
        }
    }

    public void toggleCheckbox1() {
        wait.waitForClickable(checkbox1).click();
    }

    public void toggleCheckbox2() {
        wait.waitForClickable(checkbox2).click();
    }

    public boolean isCheckbox1Selected() {
        return wait.waitForVisibility(checkbox1).isSelected();
    }

    public boolean isCheckbox2Selected() {
        return wait.waitForVisibility(checkbox2).isSelected();
    }
}

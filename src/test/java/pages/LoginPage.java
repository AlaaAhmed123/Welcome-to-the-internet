package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import utilities.WaitUtils;

public class LoginPage {

	private WebDriver driver;
	private WaitUtils wait;
	
	public LoginPage(WebDriver driver)
	{
		this.driver=driver;
		wait=new WaitUtils(driver);
	}
	// Locators
    private By txtUsername = By.id("username");
    private By txtPassword = By.id("password");
    private By btnLogin = By.cssSelector("button[type='submit']");
    private By lblMessage = By.id("flash");
    private By btnLogout = By.cssSelector(".button.secondary.radius");
    // Actions
    public void enterUsername(String username) {
        wait.waitForVisibility(txtUsername).sendKeys(username);
    }

    public void enterPassword(String password) {
        wait.waitForVisibility(txtPassword).sendKeys(password);
    }

    public void clickLogin() {
        wait.waitForClickable(btnLogin).click();
    }

    public void login(String username, String password) {
        enterUsername(username);
        enterPassword(password);
        clickLogin();
    }
    public String getMessage() {
        return wait.waitForVisibility(lblMessage).getText();
    }

    public void logout() {
        wait.waitForClickable(btnLogout).click();
    }
}

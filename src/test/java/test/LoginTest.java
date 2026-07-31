package test;

import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.LoginPage;
import utilities.ConfigReader;

public class LoginTest extends BaseTest {

    private LoginPage loginPage;

    @BeforeMethod
    public void initPages() {
        driver.get(ConfigReader.get("login_url"));
        loginPage = new LoginPage(driver);
    }

    @Test(priority = 1)
    public void validLogin() {

        loginPage.login(  ConfigReader.get("username"),
                ConfigReader.get("password"));

        Assert.assertTrue(loginPage.getMessage()
                .contains("You logged into a secure area!"));
    }

    @Test(priority = 2)
    public void invalidUsername() {

        loginPage.login("wronguser", "SuperSecretPassword!");

        Assert.assertTrue(loginPage.getMessage()
                .contains("Your username is invalid!"));
    }

    @Test(priority = 3)
    public void invalidPassword() {

        loginPage.login("tomsmith", "wrongpassword");

        Assert.assertTrue(loginPage.getMessage()
                .contains("Your password is invalid!"));
    }

    @Test(priority = 4)
    public void emptyUsername() {

        loginPage.login("", "SuperSecretPassword!");

        Assert.assertTrue(loginPage.getMessage()
                .contains("Your username is invalid!"));
    }

    @Test(priority = 5)
    public void emptyPassword() {

        loginPage.login("tomsmith", "");

        Assert.assertTrue(loginPage.getMessage()
                .contains("Your password is invalid!"));
    }

    @Test(priority = 6)
    public void logout() {

        loginPage.login("tomsmith", "SuperSecretPassword!");

        loginPage.logout();

        Assert.assertTrue(loginPage.getMessage()
                .contains("You logged out of the secure area!"));
    }
}

package test;

import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.JavaScriptAlertsPage;
import utilities.ConfigReader;

public class JavaScriptAlertsTest extends BaseTest {

    private JavaScriptAlertsPage alertsPage;

    @BeforeMethod
    public void setupPage() {

        driver.get(ConfigReader.get("alrt_url"));

        alertsPage = new JavaScriptAlertsPage(driver);
    }

    @Test(priority = 1)
    public void acceptAlert() {

        alertsPage.clickAlertButton();
        alertsPage.acceptAlert();

        Assert.assertEquals(
                alertsPage.getResultMessage(),
                "You successfully clicked an alert");
    }

    @Test(priority = 2)
    public void dismissConfirm() {

        alertsPage.clickConfirmButton();
        alertsPage.dismissAlert();

        Assert.assertEquals(
                alertsPage.getResultMessage(),
                "You clicked: Cancel");
    }

    @Test(priority = 3)
    public void enterTextInPrompt() {

        alertsPage.clickPromptButton();
        alertsPage.enterPromptText("Alaa");

        Assert.assertEquals(
                alertsPage.getResultMessage(),
                "You entered: Alaa");
    }

    @Test(priority = 4)
    public void verifyResultMessage() {

        alertsPage.clickConfirmButton();
        alertsPage.acceptAlert();

        String actual = alertsPage.getResultMessage();

        Assert.assertTrue(actual.contains("You clicked: Ok"));
    }
}
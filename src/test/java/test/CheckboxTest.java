package test;

import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.CheckboxPage;
import utilities.ConfigReader;

public class CheckboxTest extends BaseTest {

    private CheckboxPage checkboxPage;

    @BeforeMethod
    public void initialize() {
        driver.get(ConfigReader.get("check_url"));

        checkboxPage = new CheckboxPage(driver);
    }

    @Test(priority = 1)
    public void checkCheckbox1() {

        checkboxPage.checkCheckbox1();

        Assert.assertTrue(checkboxPage.isCheckbox1Selected());
    }

    @Test(priority = 2)
    public void uncheckCheckbox2() {

        checkboxPage.uncheckCheckbox2();

        Assert.assertFalse(checkboxPage.isCheckbox2Selected());
    }

    @Test(priority = 3)
    public void verifyCheckboxState() {

        Assert.assertFalse(checkboxPage.isCheckbox1Selected());
        Assert.assertTrue(checkboxPage.isCheckbox2Selected());
    }

    @Test(priority = 4)
    public void toggleCheckbox() {

        boolean before = checkboxPage.isCheckbox1Selected();

        checkboxPage.toggleCheckbox1();

        Assert.assertNotEquals(
                checkboxPage.isCheckbox1Selected(),
                before);
    }
}
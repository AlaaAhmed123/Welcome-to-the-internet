package test;

import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.DropdownPage;
import utilities.ConfigReader;

public class DropdownTest extends BaseTest {

    private DropdownPage dropdownPage;

    @BeforeMethod
    public void setupPage() {

        driver.get(ConfigReader.get("drop_url"));
        dropdownPage = new DropdownPage(driver);
    }

    @Test(priority = 1)
    public void selectOption1() {

        dropdownPage.selectOption1();

        Assert.assertEquals(
                dropdownPage.getSelectedOption(),
                "Option 1");
    }

    @Test(priority = 2)
    public void selectOption2() {

        dropdownPage.selectOption2();

        Assert.assertEquals(
                dropdownPage.getSelectedOption(),
                "Option 2");
    }

    @Test(priority = 3)
    public void verifySelectedOption() {

        dropdownPage.selectOption2();

        Assert.assertEquals(
                dropdownPage.getSelectedOption(),
                "Option 2");
    }
}
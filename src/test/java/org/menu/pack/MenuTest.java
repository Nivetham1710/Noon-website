package org.menu.pack;

import javax.xml.datatype.Duration;

import org.base.pack.BaseClass;
import org.base.pack.MainClass;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.Test;

public class MenuTest extends MainClass{
	

	MenuPage menu;

    @Test(priority = 1)
    public void verifyMainMenuVisible() {
        menu = new MenuPage(driver);
        Assert.assertTrue(menu.isElectronicsMenuVisible(),
                "Electronics menu is not visible");
    }

    @Test(priority = 2)
     public void verifySubmenuOpens() {

        // Hover or click on Electronics
        menu.MobilesOnElectronics();
        Assert.assertTrue(menu.isMobilesSubmenuVisible(),
                "Electronics submenu is not visible");
    }


    @Test(priority = 3)
    public void verifySubmenuOpensOnClick() throws InterruptedException {
        menu.clickElectronics();
        Thread.sleep(1000);
        menu.hoverOnMobiles();
      //  wait.until(ExpectedConditions.visibilityOf(menu.iphoneOption));
        menu.clickIphone();

     //   wait.until(ExpectedConditions.urlContains("iphone"));

        Assert.assertTrue(driver.getCurrentUrl().contains("iphone"),
                "iPhone page not opened");
    }


    @Test(priority = 4)
    public void verifyMenuOnResize() {
        driver.manage().window().setSize(new org.openqa.selenium.Dimension(800, 600));
        Assert.assertTrue(menu.isElectronicsMenuVisible(),
                "Menu broken on resize");
    }
//    @AfterMethod
//    public void exit() {
//    	quit();
//    }

}

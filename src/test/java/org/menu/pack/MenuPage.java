package org.menu.pack;

import org.base.pack.BaseClass;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

public class MenuPage extends BaseClass{
	WebDriver driver;
    Actions actions;

    public MenuPage(WebDriver driver) {
        this.driver = driver;
        actions = new Actions(driver);
    }
    By electronicsMenu = By.xpath("//span[text()='Electronics']");
    By fashionMenu = By.xpath("//span[text()='Fashion']");
    By mobilesAccessories = By.xpath("//a[contains(text(),'Mobiles & Accessories')]");
    By iphoneOption =By.xpath("//a[contains(text(),'iPhone')]");

    public boolean isElectronicsMenuVisible() {
        return driver.findElement(electronicsMenu).isDisplayed();
    }
    
    public boolean isMobilesSubmenuVisible() {
    	return driver.findElement(mobilesAccessories).isDisplayed();
       
    }
    public void MobilesOnElectronics() {
        WebElement ele = driver.findElement(electronicsMenu);
        actions.moveToElement(ele).perform();
    }
    public void clickElectronics() {
        driver.findElement(electronicsMenu).click();
    }
    public void hoverOnMobiles() {
        Actions act = new Actions(driver);
        act.moveToElement((WebElement) mobilesAccessories).perform();
    }
    public void clickMobilesAccessories() {
        driver.findElement(mobilesAccessories).click();
    }
    public void MobilesOnFashion() {
        actions.moveToElement(driver.findElement(fashionMenu)).perform();
    }
    public void clickIphone() {
    	driver.findElement(iphoneOption).click();
    
    }
}

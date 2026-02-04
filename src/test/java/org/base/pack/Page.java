package org.base.pack;

import java.awt.AWTException;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Page extends BaseClass {
	
	public Page() {
		PageFactory.initElements(driver, this);
	}
	@FindBy(xpath="//span[contains(text(),'Log in')]")
	public WebElement LoginText;
	
	@FindBy(xpath="//input[@id='emailInput']")
	public WebElement userName;
	
	@FindBy(xpath="//span[contains(text(),'Cont')]")
	public WebElement clickContinue;
	
	@FindBy(xpath="//input[@type='number']")
	public WebElement otp;

	@FindBy(id="search-input")
	public WebElement searchBar;
	
	@FindBy(xpath="//h2[contains(text(),'Apple')]")
	public WebElement iphone;
	
	@FindBy(xpath="//button[@type='button']")
	public WebElement btn;
	
	public boolean isSearchBarDisplayed() {
        return searchBar.isDisplayed();
    }

    public void searchProduct(String productName) throws AWTException {
    	 sendValue(searchBar,"Value" );
         searchBar.sendKeys(Keys.ENTER);
    }

    public boolean isResultDisplayed() {
        return driver.getPageSource().contains("results");
    }

    public boolean isNoResultDisplayed() {
        return driver.getPageSource().contains("No results");
    }
	
	}
	
	
	
	




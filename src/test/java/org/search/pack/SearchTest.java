package org.search.pack;

import java.awt.AWTException;
import java.time.Duration;

import org.base.pack.MainClass;
import org.base.pack.Page;
import org.openqa.selenium.Keys;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class SearchTest extends MainClass {
	
	Page p;
	@BeforeMethod
	public void object() {
		p=new Page();
		
	}
	@BeforeMethod
	public void beforetest() {
		 driver.navigate().refresh();
	}

	
	
	@AfterMethod
	public void afterTest() {
	    clearSearchBar();
	}
	public void clearSearchBar() {
	    p.searchBar.click();
	    p.searchBar.sendKeys(Keys.CONTROL + "a");
	    p.searchBar.sendKeys(Keys.DELETE);
	}

	@Test(priority=1)
	public void searchBarVisible() {
		Assert.assertTrue(p.isSearchBarDisplayed(),
                "Search bar is not visible");
	}
	@Test(priority = 2)
    public void searchValidProduct() throws AWTException {
        p.searchProduct("iPhone");
        Assert.assertTrue(p.isResultDisplayed(),
                "Search results not shown");
    }

    @Test(priority = 3)
    public void searchInvalidProduct() throws AWTException {
        p.searchProduct("abcxyz");
        Assert.assertTrue(p.isNoResultDisplayed(),
                "No result message not shown");
    }
	    @Test(priority = 4)
	    public void SearchWithInvalidProduct() throws AWTException, InterruptedException {
	 
	    	clearSearchBar();
	        p.searchProduct("abcxyz");
	        Assert.assertTrue(p.isNoResultDisplayed(),
	                "No results message not shown");
	        Thread.sleep(100);
	    }

	    @Test(priority = 5)
	    public void CaseInsensitiveSearch() throws AWTException, InterruptedException {
	    	
	    	clearSearchBar();
	       p.searchProduct("LAPTOP");
	        Assert.assertTrue(p.isResultDisplayed(),
	                "Case insensitive search failed");
	        Thread.sleep(100);
	    }

	    @Test(priority = 6)
	    public void SearchWithNumbers() throws AWTException, InterruptedException {
	   
	    	clearSearchBar();
	        p.searchProduct("53486");
	        Assert.assertTrue(driver.getPageSource().contains("No results")
	                || driver.getPageSource().contains("something has gone wrong"));
	        Thread.sleep(100);
	    }

	    @Test(priority = 7)
	    public void SearchWithSpecialCharacters() throws AWTException, InterruptedException {
	
	    clearSearchBar();
	      p.searchProduct("iphone@123!");
	        Assert.assertTrue(driver.getPageSource().contains("something has gone wrong"),
	                "Error message not displayed");
	        Thread.sleep(100);
	    }
	    

}

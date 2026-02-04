package org.base.pack;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.event.KeyEvent;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.LinkedList;
import java.util.List;
import java.util.Scanner;
import java.util.Set;
import java.util.concurrent.TimeUnit;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.github.bonigarcia.wdm.WebDriverManager;

public class BaseClass{
	public static WebDriver driver;
	public static Robot r;
	public static WebDriverWait wait;
		
		public static void driverLanuch(String name) {
			if (name.equals("chrome")) {
				WebDriverManager.chromedriver().setup();
				driver=new ChromeDriver();
			}
			else if (name.equals("edge")) {
				WebDriverManager.edgedriver().setup();
				driver=new EdgeDriver();
			}
			else {
				System.err.println("Invalid Browser");
			}	

	}
		public static void urlLanuch(String name) {
			driver.get(name);
			driver.manage().window().maximize();
		}
		public static void imTime(int sec) {
			driver.manage().timeouts().implicitlyWait(sec, TimeUnit.SECONDS);
		}
		public static void send(WebElement ref) {
			ref.sendKeys();
			}
		public static void actions(WebElement i) throws AWTException, InterruptedException {
			Actions a=new Actions(driver);
			a.contextClick(i).perform();		
		}
		
		public boolean visibleCheck(WebElement ref) {
		return ref.isDisplayed();
		}
		public boolean Displayed(WebElement ref) {
			return ref.isDisplayed();
		}
		public boolean enabledCheck(WebElement ref) {
			return ref.isEnabled();
		}
		public void click(WebElement ref) {
			waitForClickable(ref).click();
		}
		public static void sendValue(WebElement ref,String value) {
			waitForClickable(ref).clear();
			ref.sendKeys(value);
		}
		public static WebElement waitForVisibility(WebElement element) {
	        return wait.until(ExpectedConditions.visibilityOf(element));
	    }

	    public static WebElement waitForClickable(WebElement element) {
	        return wait.until(ExpectedConditions.elementToBeClickable(element));
	    }
	 
		public static void robot() throws AWTException {
			r=new Robot();
			r.keyPress(KeyEvent.VK_ENTER);
			r.keyRelease(KeyEvent.VK_ENTER);
			
		}
		public static void down() throws AWTException {
			r=new Robot();
			r.keyPress(KeyEvent.VK_DOWN);
			r.keyRelease(KeyEvent.VK_DOWN);
		}
		public static void phone() {
			driver.findElement(By.xpath("//h2[contains(text(),'Apple')]"));
			}
		
	
		public static void windowHandling() {
			Set<String> in=driver.getWindowHandles();
			List<String> li=new LinkedList<>();
			li.addAll(in);
			driver.switchTo().window(li.get(2));
			
			driver.findElement(By.xpath("//h2[contains(text(),'Apple')]")).click();
			 List<String> windows = new LinkedList<>(driver.getWindowHandles());
			 driver.switchTo().window(windows.get(1));

			    //driver.findElement(By.xpath("//h2[contains(text(),'Apple')]")).click();
		}
		
//		public static String excelRead(String filePath, String sheetName, int row, int col) throws IOException {
//	      File f=new File(filePath);
//			
//			FileInputStream fis=new FileInputStream(f);
//			
//			Workbook w=new XSSFWorkbook(fis);
//			Sheet s = w.getSheet(sheetName);
//			Row r = s.getRow(row);
//			Cell c= r.getCell(col);
//			String str = c.toString();
//			return str;
//			
//		}
		public static void refresh() {
			driver.navigate().refresh();
		}
	
		public static void quit() {
			driver.quit();
		}
	

}

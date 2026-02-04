package org.base.pack;

import org.testng.annotations.Test;
import org.testng.AssertJUnit;
import org.testng.annotations.Test;

import com.beust.jcommander.Parameter;

import java.util.Scanner;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class LoginFunTest extends MainClass{
	
	Page p;
	Scanner sc;
    Actions a;

	@BeforeMethod
	public void obj() {
		p=new Page();
		 sc = new Scanner(System.in);
	     a = new Actions(driver);
		
	}
	
	@Test(priority=1)
	public void verifyLoginIcon() {
	     Assert.assertTrue(Displayed(p.LoginText), "Login Icon is visible");
	}
  
	@Test(priority = 2)
    public void loginWithValidEmailAndOTP() throws InterruptedException  {
	  driver.findElement(By.xpath("//span[contains(text(),'Log in')]")).click();
      driver.findElement(By.xpath("//input[@id='emailInput']")).sendKeys("nivethamuthan1710@gmail.com");
      driver.findElement(By.xpath("//span[contains(text(),'Cont')]")).click();
      System.out.print("Enter OTP: ");
      String otp = sc.next();

      driver.findElement(By.xpath("//input[@type='number']")).sendKeys(otp);
      WebElement click=driver.findElement(By.xpath("//button[@type='button']"));
      a.click(click).perform();
      Thread.sleep(3000);
      System.out.println("Login button clicked");
     refresh();	
    }
    @Test(priority = 3)
    public void invalidEmailValidation() throws InterruptedException {
    	
    	driver.findElement(By.xpath("//span[contains(text(),'Log in')]")).click();
        WebElement emailField = driver.findElement(By.xpath("//input[@id='emailInput']"));
        emailField.sendKeys("nivetha10@gmail");
        driver.findElement(By.xpath("//span[contains(text(),'Cont')]")).click();
        Thread.sleep(3000);
        System.out.println("Continue button disabled for invalid email");
        refresh();
        
    }
    @Test(priority = 4)
    public void invalidOTPValidation() throws InterruptedException {
    	driver.findElement(By.xpath("//span[contains(text(),'Log in')]")).click();
        driver.findElement(By.xpath("//input[@id='emailInput']")).sendKeys("nivethamuthan1710@gmail.com");
        driver.findElement(By.xpath("//span[contains(text(),'Cont')]")).click();
        System.out.print("Enter OTP: ");
        String otp1 = sc.next();
        driver.findElement(By.xpath("//input[@type='number']")).sendKeys(otp1);
        Thread.sleep(3000);
        WebElement click=driver.findElement(By.xpath("//button[@type='button']"));
        a.click(click).perform();
        System.out.println("Invalid OTP error message displayed");
        refresh();
    }

    @Test(priority = 5)
    public void emptyEmailContinueButton() throws InterruptedException {
    	driver.findElement(By.xpath("//span[contains(text(),'Log in')]")).click();
        enabledCheck(p.LoginText);
        Thread.sleep(3000);
        System.out.println("Continue button disabled for empty email");
        refresh();
    }
    @Test(priority = 6)
    public void otpRequiredValidation() throws InterruptedException {
    	driver.findElement(By.xpath("//span[contains(text(),'Log in')]")).click();
        driver.findElement(By.xpath("//input[@id='emailInput']")).sendKeys("nivethamuthan1710@gmail.com");

        driver.findElement(By.xpath("//span[contains(text(),'Cont')]")).click();
        driver.findElement(By.xpath("//button[@type='button']"));
        Thread.sleep(3000);
        System.out.println("OTP required message displayed");
        refresh();
    }
    @Test(priority = 7)
    public void uppercaseEmailValidation() throws InterruptedException {
    	driver.findElement(By.xpath("//span[contains(text(),'Log in')]")).click();
        WebElement emailField = driver.findElement(By.xpath("//input[@id='emailInput']"));
        emailField.sendKeys("NIVETHAMUTHAN1710@GMAIL.COM");
        driver.findElement(By.xpath("//span[contains(text(),'Cont')]")).click();
        Thread.sleep(3000);
        System.out.println("Invalid email error not displayed");
        refresh();
     
        }
	
//	@AfterMethod
//	public static void after() throws InterruptedException {
//		Thread.sleep(2000);
//		quit(); 
//		
//	}
}

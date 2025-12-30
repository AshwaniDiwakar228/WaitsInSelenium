package com.WaitsInSelenium;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

import utility.Helper;

public class explicitWait {
	public WebDriver driver;

	@Test
	public void setUp() {
		driver = Helper.startBrowser("Chrome");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://www.easemytrip.com/");
	    	driver.findElement(By.xpath("//input[@id='FromSector_show']")).sendKeys("Bangalore");
	    	driver.findElement(By.xpath("//input[@id='Editbox13_show']")).sendKeys("Delhi");

	   // 	driver.findElement(By.xpath("")).click();
	    	
	    	
	    	WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(10));
	    	WebElement myLink=wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector(".srchBtnSe")));
	    	myLink.click();
	    	driver.quit();
	    	
	    	
	}


}

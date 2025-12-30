package com.WaitsInSelenium;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.Test;

import utility.Helper;

public class ImplicitWaits {
	public WebDriver driver;

	@Test
	public void setUp() {
		driver = Helper.startBrowser("Edge");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://www.google.co.in");
		driver.findElement(By.name("q")).sendKeys("easemytrip"+Keys.ENTER);
		driver.quit();
	}
}

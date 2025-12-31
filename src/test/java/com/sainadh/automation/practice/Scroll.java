package com.sainadh.automation.practice;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class Scroll {
	@Test
	public void Scroll() throws Throwable
	{
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(20));
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.get("https://testautomationpractice.blogspot.com/");
		JavascriptExecutor jse=(JavascriptExecutor)driver;
		Thread.sleep(2000);
		// Scroll to bottom
		jse.executeScript("window.scrollTo(0,document.body.scrollHeight);");
		Thread.sleep(2000);
		jse.executeScript("window.scrollTo(0,0);");
		Thread.sleep(2000);
		//Scroll to particular element
		WebElement appleLink = driver.findElement(By.linkText("Apple"));
		//jse.executeScript("arguments[0].scrollIntoView(true);", appleLink);
		jse.executeScript("arguments[0].scrollIntoView({block:'center'});", appleLink);
		
		
	}

}

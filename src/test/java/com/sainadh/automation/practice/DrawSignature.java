package com.sainadh.automation.practice;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.Test;

public class DrawSignature {
	@Test
	public void drawSignature() throws Throwable
	{
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(20));
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.get("https://szimek.github.io/signature_pad/");
		Actions ac=new Actions(driver);
		WebElement drawArea = driver.findElement(By.id("canvas-wrapper"));
		Thread.sleep(2000);
		ac.doubleClick(drawArea).perform();
		/*ac.moveToElement(drawArea, 20, 20)
	       .clickAndHold()
	       .moveByOffset(40, 10)
	       .moveByOffset(30, -20)
	       .release()
	       .perform();*/
		
	}

}

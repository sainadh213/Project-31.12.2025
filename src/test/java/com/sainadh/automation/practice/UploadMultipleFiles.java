package com.sainadh.automation.practice;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class UploadMultipleFiles {
	@Test
	public void uploadMultipleFiles()
	{
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(20));
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.get("https://testautomationpractice.blogspot.com/");
		WebElement uploadFile = driver.findElement(By.id("multipleFilesInput"));
		String file1=System.getProperty("user.dir")+"\\src\\test\\resources\\Files\\Agile.png";
		String file2=System.getProperty("user.dir")+"\\src\\test\\resources\\Files\\Bug Report.png";
		String file3=System.getProperty("user.dir")+"\\src\\test\\resources\\Files\\Defect Life Cycle.png";
		uploadFile.sendKeys(file1+"\n"+file2+"\n"+file3);

		//uploadFile.sendKeys("D:\\Testing Notes\\Jira.png"+"\n"+"D:\\Testing Notes\\Bug Report.png"+"\n"+"D:\\Testing Notes\\Agile.png");
	}

}

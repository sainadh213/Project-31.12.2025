package com.sainadh.automation.practice;

import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class MultipleWindows {
	@Test
	public void switchMultipleWindows() throws Throwable {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(20));
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.get("https://testautomationpractice.blogspot.com/");
		String parentWindow = driver.getWindowHandle();
		System.out.println("Parent window Title is : " + driver.getTitle());
		System.out.println(parentWindow);
		driver.findElement(By.xpath("//button[text()='New Tab']")).click();

		Set<String> allWindows = driver.getWindowHandles();
		String childWindow = null;
		for (String win : allWindows) {
			if (!win.equals(parentWindow)) {
				childWindow = win;
			}

		}
		driver.switchTo().window(childWindow);
		System.out.println("Child window Title is : " + driver.getTitle());

	}

}

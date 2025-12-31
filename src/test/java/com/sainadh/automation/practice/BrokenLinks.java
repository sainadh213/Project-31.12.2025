package com.sainadh.automation.practice;

import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class BrokenLinks {
	@Test
	public void checkBrokenLinks() throws Throwable
	{
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://testautomationpractice.blogspot.com/");
		driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(10));
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		List<WebElement> allLinks = driver.findElements(By.tagName("a"));
		System.out.println(allLinks.size());
		for(WebElement link:allLinks)
		{
			String linkUrl = link.getAttribute("href");
			if(linkUrl==null || linkUrl.isEmpty())
			{
				System.out.println(linkUrl+"-is empty");
				continue;
			}
			URL url=new URL(linkUrl);
			HttpURLConnection connection = (HttpURLConnection) url.openConnection();
			connection.setConnectTimeout(5000);
			connection.connect();
			
			int statusCode=connection.getResponseCode();
			if(statusCode>=400)
			{
				System.out.println(linkUrl+"-is broken");
			}
			else
				System.out.println(linkUrl+"-is valid");
			
		}
		


}}

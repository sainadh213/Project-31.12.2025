package com.sainadh.automation.practice;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class HandlingDynamicTable {
	@Test
	public void handlingDynamicTable() {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(10));
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://testautomationpractice.blogspot.com/");
		// To find number of Rows
		List<WebElement> rows = driver.findElements(By.xpath("//table[@id='taskTable']/tbody/tr"));
		int numberOfRows = rows.size();
		// To find number of Columns
		List<WebElement> columns = driver.findElements(By.xpath("//table[@id='taskTable']/thead//th"));
		int numberOfColumns = columns.size();
		System.out.println("Number of Rows are:" + numberOfRows + "\n" + "Number of Columnes are:" + numberOfColumns);
		// To check the given text present in table
		boolean found = false;
		String searchText="Chrome";
		for (int i = 1; i <= numberOfRows; i++) {
			for (int j = 1; j <= numberOfColumns; j++) {
				String cellData = driver
						.findElement(By.xpath("//table[@id='taskTable']/tbody/tr[" + i + "]/td[" + j + "]")).getText();
				if (cellData.equalsIgnoreCase(searchText)) {
					System.out.println("The given text present in row " + i + " and column " + j);
					found = true;
					break;
				}

			}

			if (found)

				break;

		}
		if (!found)
			System.out.println("The given text is not present in table");
	}
}

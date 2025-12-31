package com.sainadh.automation.tests;

import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.sainadh.automation.driver.BaseTest;
import com.sainadh.automation.pages.HomePage;
import com.sainadh.automation.pages.LoginPage;
import com.sainadh.automation.utils.FileUtil;

@Listeners(com.sainadh.automation.listeners.MyListener.class)
public class LoginTest extends BaseTest {
	
	FileUtil fu;
	HomePage hp;
	LoginPage lp;

	@Test(priority = 0)
	public void loginWithValidCredentials() {
		hp = new HomePage(driver);
		lp = new LoginPage(driver);
		hp.clickOnMyAccountDM();
	hp.clickOnLoign();
		//hp.clickOnSpecificButton("Login");
		lp.enterEmail("sainadh123@gmail.com");
		lp.enterPassword("sainadh@123");
		lp.clickOnLogin();
		Assert.assertTrue(hp.editYourAccountOptionIsDisplayed());
		hp.clickOnMyAccountDM();
		hp.clickOnLogout();
	}
	@Test(priority = 1)
	public void loginWithValidCredentialsUsingExcel() throws Throwable {
		hp = new HomePage(driver);
		lp = new LoginPage(driver);
		hp.clickOnMyAccountDM();
		hp.clickOnLoign();
		//hp.clickOnSpecificButton("Login");
		fu = new FileUtil();
		String username = fu.readDataFromExcel("ValidLoginCredentials", 1, 0);
		String password = fu.readDataFromExcel("ValidLoginCredentials", 1, 1);
		lp.enterEmail(username);
		lp.enterPassword(password);
		lp.clickOnLogin();
		Assert.assertTrue(hp.editYourAccountOptionIsDisplayed());
		hp.clickOnMyAccountDM();
		hp.clickOnLogout();
	}
	@Test(dataProvider = "validCredentialsData", priority = 2)
	public void validLoginWIthDataProvider(String username, String password) {
		hp = new HomePage(driver);
		lp = new LoginPage(driver);
		hp.clickOnMyAccountDM();
		hp.clickOnLoign();
		//hp.clickOnSpecificButton("Login");
		lp.enterEmail(username);
		lp.enterPassword(password);
		lp.clickOnLogin();
		Assert.assertTrue(hp.editYourAccountOptionIsDisplayed());
		hp.clickOnMyAccountDM();
		hp.clickOnLogout();
	}

	@DataProvider(name = "validCredentialsData")
	public Object[][] supplyData() throws Throwable {
		fu = new FileUtil();
		Object[][] data = fu.getDataFromExcelToDataProvider("ValidLoginCredentials");
		return data;
	}
	@Test(dataProvider = "invalidCredentialsData",priority = 3)
	public void invalidCredentials(String username,String password)
	{
		hp = new HomePage(driver);
		lp = new LoginPage(driver);
		hp.clickOnMyAccountDM();
		hp.clickOnLoign();
		//hp.clickOnSpecificButton("Login");
		lp.enterEmail(username);
		lp.enterPassword(password);
		lp.clickOnLogin();
		Assert.assertTrue(lp.invalidCredentailsWarningMessageIsDisplayed());
	}
	@DataProvider(name="invalidCredentialsData")
	public Object[][] gerDataFromExcel() throws Exception {
		fu=new FileUtil();
		Object[][] data = fu.getDataFromExcelToDataProvider("InValidLoginCredentials");
		return data;
		
	}

	

}

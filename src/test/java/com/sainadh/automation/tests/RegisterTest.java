package com.sainadh.automation.tests;

import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.sainadh.automation.driver.BaseTest;
import com.sainadh.automation.pages.HomePage;
import com.sainadh.automation.pages.RegisterPage;
import com.sainadh.automation.utils.FileUtil;


@Listeners(com.sainadh.automation.listeners.MyListener.class)
public class RegisterTest extends BaseTest {
	HomePage hp;
	FileUtil fu;
	RegisterPage rp;

	@Test(dataProvider = "getDataFromExcel")
	public void registration(String firstname,String lastname,String emial,String telephone,String password,String ConfirmPassword) {
		hp = new HomePage(driver);
		rp=new RegisterPage(driver);
		hp.clickOnMyAccountDM();
		hp.clickOnRegiter();
		rp.enterFirstname(firstname);
		rp.enterLastname(lastname);
		rp.enterEmail(emial);
		rp.enterPhonenumber(telephone);
		rp.enterPassoword(password);
		rp.enterConfirmPassword(password);
		rp.clickOnPrivacyCheckbox();
		rp.clickOnContinueBtn();
		Assert.assertTrue(rp.accountCreationConfirmationIsDisplayed());
		hp.clickOnMyAccountDM();
		hp.clickOnLogout();
	}
	@DataProvider(name="getDataFromExcel")
	public Object[][] registrationData() throws Exception
	{
		fu=new FileUtil();
		Object[][] data = fu.getDataFromExcelToDataProvider("Registration");
		return data;
	}

}

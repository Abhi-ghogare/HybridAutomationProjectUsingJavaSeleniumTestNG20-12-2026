package com.tutorialsninja.qa.testcases;

import org.testng.annotations.Test;

import com.tutorialsninja.qa.base.BaseClass;
import com.tutorialsninja.qa.pages.HomePage;
import com.tutorialsninja.qa.pages.LoginPage;
import com.tutorialsninja.qa.utils.Utilities;

public class LoginTest extends BaseClass {

	public LoginTest() {
		super();
	}
	@Test(dataProvider = "loginData", dataProviderClass = Utilities.class)
	public void verifyLoginWithValidCredentials(String email,String password) {
		HomePage hp=new HomePage(driver);
		hp.clickAccountbtn();
		hp.clickLogin();
		LoginPage lp=new LoginPage(driver);
		lp.login(email,password);
		
	}

//	@Test(priority = 2)
//	public void verifyLoginWithInValidCredentials() {
//		WebElement x = driver.findElement(By.xpath("//a/span[normalize-space(text()='My Account')][1]"));
//		x.click();
//		driver.findElement(By.xpath("//a[text()='Login'][1]")).click();
//
//		WebElement z = driver.findElement(By.id("input-email"));
//		z.clear();
//		z.sendKeys("");
//		WebElement r = driver.findElement(By.id("input-password"));
//		r.clear();
//		r.sendKeys("");
//		driver.findElement(By.xpath("//input[@value='Login']")).click();
//
//	}

}

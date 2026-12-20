package com.tutorialsninja.qa.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class HomePage {
	public WebDriver driver;

	public HomePage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	@FindBy(xpath = "//a/span[normalize-space(text()='My Account')][1]")
	private WebElement Accountbtn;
	@FindBy(xpath = "//a[text()='Login'][1]")
	private WebElement Loginbtn;
	@FindBy(xpath = "//a[normalize-space()='Register']")
	private WebElement Registerbtn;

	public void clickAccountbtn() {
		Accountbtn.click();
	}

	public void clickLogin() {
		Loginbtn.click();
	}

	public void clickRegister() {
		Registerbtn.click();
	}

}

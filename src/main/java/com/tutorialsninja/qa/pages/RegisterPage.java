package com.tutorialsninja.qa.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class RegisterPage {

	public WebDriver driver;

	public RegisterPage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	@FindBy(id = "input-firstname")
	WebElement firstName;

	@FindBy(id = "input-lastname")
	WebElement lastName;

	@FindBy(id = "input-email")
	WebElement email;

	@FindBy(id = "input-telephone")
	WebElement telephone;

	@FindBy(id = "input-password")
	WebElement password;

	@FindBy(id = "input-confirm")
	WebElement confirmPassword;

	@FindBy(xpath = "//input[@type='checkbox']")
	WebElement agreeCheckbox;

	@FindBy(xpath = "//input[@type='submit']")
	WebElement continueButton;

	@FindBy(xpath = "//h1[text()='Your Account Has Been Created!']")
	WebElement registrationcmpmsg;
	@FindBy(xpath = "//input[@id='input-firstname']/following-sibling::div")
	WebElement firstNameValidationMsg;

	@FindBy(xpath = "//input[@id='input-lastname']/following-sibling::div")
	WebElement lastNameValidationMsg;

	public void enterFirstName(String fname) {
		firstName.sendKeys(fname);
	}

	public void enterLastName(String lname) {
		lastName.sendKeys(lname);
	}

	public void enterEmail(String emailAddress) {
		email.sendKeys(emailAddress);
	}

	public void enterTelephone(String phone) {
		telephone.sendKeys(phone);
	}

	public void enterPassword(String pwd) {
		password.sendKeys(pwd);
	}

	public void enterConfirmPassword(String confirmPwd) {
		confirmPassword.sendKeys(confirmPwd);
	}

	public void clickAgreeCheckbox() {
		agreeCheckbox.click();
	}

	public void clickContinueButton() {
		continueButton.click();
	}

	public void registerAcc(String fname, String lname, String emailAddress, String phone, String pwd,
			String confirmPwd) {
		enterFirstName(fname);
		enterLastName(lname);
		enterEmail(emailAddress);
		enterTelephone(phone);
		enterPassword(pwd);
		enterConfirmPassword(confirmPwd);
		clickAgreeCheckbox();
		clickContinueButton();
	}

	public String getRegistrationSuccessMessage() {
		String actualMsg = registrationcmpmsg.getText();
		return actualMsg;
	}
	// Click submit without entering details
	public void clickSubmitButton() {
	    continueButton.click();
	}

	// Get First Name validation message
	public String getFirstNameValidationMsg() {
	    return firstNameValidationMsg.getText();
	}

	// Get Last Name validation message
	public String getLastNameValidationMsg() {
	    return lastNameValidationMsg.getText();
	}

}

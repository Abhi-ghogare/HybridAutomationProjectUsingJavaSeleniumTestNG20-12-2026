package com.tutorialsninja.qa.testcases;

import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.tutorialsninja.qa.base.BaseClass;
import com.tutorialsninja.qa.pages.HomePage;
import com.tutorialsninja.qa.pages.RegisterPage;
import com.tutorialsninja.qa.utils.Utilities;

public class RegisterTest extends BaseClass {
	HomePage hp;
	RegisterPage rp;

	public RegisterTest() {
		super();
	}

	@BeforeMethod
	public void setupPages() {
		hp = new HomePage(driver);
		rp = new RegisterPage(driver);
	}

	@Test(priority = 1)
	public void RegisterMethod() {

		hp.clickAccountbtn();
		hp.clickRegister();

		rp.registerAcc("ramnarayan", "yadav", Utilities.generateEmailWithTimeStamp(), "7676768989", "King@1234",
				"King@1234");

	    String actualMsg = rp.getRegistrationSuccessMessage();

	    Assert.assertEquals(
	        actualMsg,
	        "Your Account Has Been Created!"
	    );

	}

	@Test(priority = 2)
	public void verifyRegisterAccountWithoutFillingDetails() {

	    hp.clickAccountbtn();
	    hp.clickRegister();

	    // Click submit button without entering details
	    rp.clickSubmitButton();

	    // Verify First Name validation
	    String actualFirstNameMsg = rp.getFirstNameValidationMsg();

	    Assert.assertEquals(
	        actualFirstNameMsg,
	        "First Name must be between 1 and 32 characters!"
	    );

	    // Verify Last Name validation
	    String actualLastNameMsg = rp.getLastNameValidationMsg();

	    Assert.assertEquals(
	        actualLastNameMsg,
	        "Last Name must be between 1 and 32 characters!"
	    );
	}
}

package tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.AddContactFunctionality;
import pages.UIAndResponsiveness;

public class UIAndResponsivenessTest extends BaseTest{
	
	 @Test(priority = 1)
	    public void verifyAlignmentOfFieldsOnAddContactForm() {

	        UIAndResponsiveness ui = new UIAndResponsiveness(driver);

	        logStep("Login to application");
	        ui.login("sana@gmail.com", "Sana@123");

	        logStep("Open Add Contact form");
	        ui.clkaddcontactbtn();

	        logStep("Verify all fields are displayed");
	        Assert.assertTrue(ui.areAddContactFieldsDisplayed(),
	                "Some fields are not displayed on Add Contact form!");
	        logPass(ui.areAddContactFieldsDisplayed()+ "all field displayed");

	        logStep("Verify fields are aligned");
	        Assert.assertTrue(ui.areFieldsAlignedVertically(),
	                "Fields are not properly aligned!");
	        logPass(ui.areFieldsAlignedVertically()+ "fields are properly alignmed");
	         
	    }
	 
	 @Test(priority = 2)
	    public void verifyToastOrSuccessMessageOnAddContact() {

	        UIAndResponsiveness ui = new UIAndResponsiveness(driver);
	        AddContactFunctionality test=new AddContactFunctionality(driver);

	        logStep("Login to application");
	        ui.login("sana@gmail.com", "Sana@123");

	        logStep("Open Add Contact form");
	        ui.clkaddcontactbtn();

	        logStep(" Enter firstname");
			test.etrfirstname("");
			logStep(" Enter lastname");
			test.etrlastname("test");
			logStep("Enter Date fo birth");
			test.etrDOB("2025-12-12");
			logStep("Enter email");
			test.etremail("hanu@gmail.com");
			logStep("Enter phonenumber");
			test.etrphone("8790909090");
			logStep("Enter street address1");
			test.etrstreetadd1("Bangalore");
			logStep("Enter street address2");
			test.etrstreetadd2("Bangalore");
			logStep("Enter city");
			test.etrcity("Bangalore");
			logStep("Enter state");
			test.etrstate("Karnataka");
			logStep("Enter code");
			test.etrcode("560040");
			logStep("Enter India");
			test.etrcountry("India");
			logStep("click submit button");
			test.clksubmitbtn();
	        
	        logStep("Verify toast message is displayed");
	        Assert.assertTrue(ui.isToastMessageDisplayed(),
	                "Success / toast message was not displayed!");
	    }

}

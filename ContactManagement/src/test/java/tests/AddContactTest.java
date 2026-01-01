package tests;

import java.time.Duration;

import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.AddContactFunctionality;

public class AddContactTest extends BaseTest{
	
//	@Test(priority=1)
	public void login()
	{
		AddContactFunctionality test=new AddContactFunctionality(driver);
		test.etremailforLogin("sana@gmail.com");
		test.etrpassword("Sana@123");
		test.submitbtnLogin();
	
}



	@Test(priority=1)
	public void validdetails() throws InterruptedException
	{
		logStep("Test started : Entering valid details ");
		AddContactFunctionality test=new AddContactFunctionality(driver);
		
		logStep("Login into system");
		test.etremailforLogin("sana@gmail.com");
		test.etrpassword("Sana@123");
		test.submitbtnLogin();
		
		
		logStep("click addcontact button");
		test.clkaddcontactbtn();
		logStep("Enter firstname");
		//Thread.sleep(2000);
		test.etrfirstname("Hanu");
		logStep("Enter lastname");
		test.etrlastname("test");
		logStep("Enter Date fo birth");
		test.etrDOB("2025-12-12");
		logStep("Enter email");
		test.etremail("delete1@gmail.com");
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
		
		String message = test.errormsg();
		
		Assert.assertNull(message, "Contact was NOT added successfully. Error found: " + message);

		logPass("Contact added successfully. No error message shown.");

		/*
		String message=test.errormsg();
		if(message!=null)
		{
			logPass("Addcontact success =" +message);
			System.out.println("Addcontact success =" +message);
		}
		else
		{
			logFail("Addcontact not success =" +message);
			System.out.println("Addcontact not success =" +message);
		}
		*/
	}
	
	@Test(priority=2)
	public void missingrequiredfield() throws InterruptedException
	{
		logStep("Test started : missing reuired field ");
		AddContactFunctionality test=new AddContactFunctionality(driver);
		
		logStep("Login into system");
		test.etremailforLogin("sana@gmail.com");
		test.etrpassword("Sana@123");
		test.submitbtnLogin();
		
		
		logStep("click addcontact button");
		test.clkaddcontactbtn();
		logStep(" Do not Enter firstname");
		test.etrfirstname("");
		logStep("Do not Enter lastname");
		test.etrlastname("");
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
		
		String message = test.errormsg();
		
		Assert.assertNotNull(message, "Expected error message, but none was displayed!");

		logPass("Validation error displayed as expected: " + message);

		/*
		String message=test.errormsg();
		System.out.println(message);
		if(message!=null)
		{
			logPass("Addcontact not success =" +message);
			System.out.println("Addcontact success =" +message);
		}
		else
		{
			logFail("Addcontact success =" +message);
			System.out.println("Addcontact not success =" +message);
		}
		*/
	}
	
	@Test(priority=3)
	public void Alphanumaricinphonefield() throws InterruptedException
	{
		logStep("Test started : Entering Alphanumaric in phone field ");
		AddContactFunctionality test=new AddContactFunctionality(driver);
		
		logStep("Login into system");
		test.etremailforLogin("sana@gmail.com");
		test.etrpassword("Sana@123");
		test.submitbtnLogin();
		
		
		logStep("click addcontact button");
		test.clkaddcontactbtn();
		logStep(" Enter firstname");
		test.etrfirstname("Hanu");
		logStep(" Enter lastname");
		test.etrlastname("test");
		logStep("Enter Date fo birth");
		test.etrDOB("2025-12-12");
		logStep("Enter email");
		test.etremail("hanu@gmail.com");
		logStep("Enter Alphanumeric in phonenumber field");
		test.etrphone("879090AaAA");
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
		
		String message = test.errormsg();

		Assert.assertNotNull(message, "Expected error message, but none was displayed!");

		logPass("Validation error displayed as expected: " + message);
/*
		String message=test.errormsg();
		System.out.println(message);
		if(message!=null)
		{
			logPass("Addcontact not success =" +message);
			System.out.println("Addcontact success =" +message);
		}
		else
		{
			logFail("Addcontact success =" +message);
			System.out.println("Addcontact not success =" +message);
		}
		*/
	}
	
	@Test(priority=4)
	public void Duplicatecontactdetails() throws InterruptedException
	{
		logStep("Test started : Entering duplicate contact details ");
		AddContactFunctionality test=new AddContactFunctionality(driver);
		
		logStep("Login into system");
		test.etremailforLogin("sana@gmail.com");
		test.etrpassword("Sana@123");
		test.submitbtnLogin();
		
		
		logStep("click addcontact button");
		test.clkaddcontactbtn();
		logStep(" Enter firstname");
		test.etrfirstname("Hanu");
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
		
		String message = test.errormsg();
		
		boolean duplicate=test.iserrormsgDisplayed();

		Assert.assertNotNull(message, "Expected error message, but none was displayed!");

		logPass("Validation error displayed as expected: " + message);

		/*
		String message=test.errormsg();
		System.out.println(message);
		if(message!=null)
		{
			logPass("Addcontact not success =" +message);
			System.out.println("Addcontact success =" +message);
		}
		else
		{
			logFail("Addcontact success =" +message);
			System.out.println("Addcontact not success =" +message);
		}
		*/
	}
	
	@Test(priority=5)
	public void Formshouldresetfornewentry() throws InterruptedException
	{
		logStep("Test started : form should be clear for new entry ");
		AddContactFunctionality test=new AddContactFunctionality(driver);
		
		logStep("Login into system");
		test.etremailforLogin("sana@gmail.com");
		test.etrpassword("Sana@123");
		test.submitbtnLogin();
		
		
		test.clkaddcontactbtn();
		
		test.etrfirstname("Hanuman");
		
		test.etrlastname("test");
		
		test.etrDOB("2025-17-17");
		
		test.etremail("hanuman@gmail.com");
		
		test.etrphone("8790900000");
		
		test.etrstreetadd1("Bangalore");
		
		test.etrstreetadd2("Bangalore");
		
		test.etrcity("Bangalore");
		
		test.etrstate("Karnataka");
		
		test.etrcode("560040");
		
		test.etrcountry("India");
		
		test.clksubmitbtn();
		
		test.waitforaddcontactform();
		
		Assert.assertTrue(test.isFormCleared(),"Form is not cleared !");
		
	}
	
	
	
	
}

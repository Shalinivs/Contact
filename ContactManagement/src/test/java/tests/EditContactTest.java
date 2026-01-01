package tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.AddContactFunctionality;
import pages.EditContactFunctionality;

public class EditContactTest extends BaseTest{

	
//	@Test(priority=1)
	public void login() throws InterruptedException
	{
		EditContactFunctionality test=new EditContactFunctionality(driver);
		test.etremailforLogin("sana@gmail.com");
		test.etrpassword("Sana@123");
		test.submitbtnLogin();
		
		Thread.sleep(2000);
		test.clkemaillinkoncontactpage();
		
		System.out.println("Edit contact page will open");
}
      @Test(priority=1)
	public void EditEmailAndPhone() throws InterruptedException
	{
		String oldemail="sana@gmail.com";
	    String oldphoneno="9123456789";
	    
	    String newemail="sana123@gmail.com";
	    String newphoneno="9890789111";
		
		logStep("Editing email or phone number it should update in list");
		EditContactFunctionality test=new EditContactFunctionality(driver);
		test.etremailforLogin("sana@gmail.com");
		test.etrpassword("Sana@123");
		test.submitbtnLogin();
		
		logStep("Navigate to contact details page by clicking emaillink on addcontact page");
	    test.clkemaillinkoncontactpage();
	   
	    System.out.println("contact details page opened");
	 
	    
	    logStep("click on edit contact");
	    test.clkeditcontact();
	    
	    logStep("edit email enter new email");
	    test.editemail("sana123@gmail.com");
	    logStep("edit phone enter new phone");
	    test.editphone("9890789111");
	    logStep("click on submit button");
	    test.clksubmitbtnonedit();
	    
		Assert.assertEquals(test.getemailvalue(), newemail, "edited new email not updated");
		Assert.assertEquals(test.getphonevalue(), newphoneno, "edited new phone number not updated");
		
		 logStep("Contact updated successfully");

	}
	
	@Test(priority=2)
	public void Removelastnameduringedit()
	{
		logStep("Editing email or phone number it should update in list");
		EditContactFunctionality test=new EditContactFunctionality(driver);
		test.etremailforLogin("sana@gmail.com");
		test.etrpassword("Sana@123");
		test.submitbtnLogin();
		
		logStep("Navigate to contact details page by clicking emaillink on addcontact page");
	    test.clkemaillinkoncontactpage();
	   
	    logStep("click on edit contact");
	    test.clkeditcontact();
	    
	    test.clklastname();
	    
	    test.clksubmitbtnonedit();
	    
	   String message= test.geterrormsg();
	   
	   
	   Assert.assertNotNull(message,"error message not found");
	   
	   logPass("get validation error lastname required");
	}
	
	
	
	
	
	
}

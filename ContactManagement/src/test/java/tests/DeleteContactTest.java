package tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.DeleteContactFunctionality;


public class DeleteContactTest extends BaseTest{

	
	@Test(priority=1)
	public void Userclickdelete()
	{
		logStep("Test start : check Delete the contact ");
		DeleteContactFunctionality test=new DeleteContactFunctionality(driver);
		
		logStep("Login into system");
		test.etremailforLogin("sana@gmail.com");
		test.etrpassword("Sana@123");
		test.submitbtnLogin();
		
		 String emailToDelete = "delete1@gmail.com";
		/*
		Assert.assertTrue(test.isContactPresent(emailToDelete),
                "Contact not present before deletion!");
*/
		
		logStep("Navigate to contact details page by clicking emaillink on addcontact page");
	    test.clkemaillinkoncontactpage();
	   
	    logStep("click on delete contact button ");
	    test.clkdeletecontact();
	    
	    logStep("Accept the delete Alert");
	    test.acceptDeleteAlert();
	    
	    test.waitUntilContactDeleted(emailToDelete);
	    
        Assert.assertFalse(test.isContactPresent(emailToDelete),
                "Contact still present after deletion!");
        
	    logPass("Deleted contact successfully");
	      
	}
	

	@Test(priority=2)
	public void ConfirmationAlertappear()
	{
		logStep("Test start : check the delete confirmation alert");
		DeleteContactFunctionality test=new DeleteContactFunctionality(driver);
		logStep("login into system");
		test.etremailforLogin("sana@gmail.com");
		test.etrpassword("Sana@123");
		test.submitbtnLogin();
		
		 String emailToDelete = "delete2@gmail.com";
		
		 /*
		Assert.assertTrue(test.isContactPresent(emailToDelete),
                "Contact not present before deletion!");
*/
		
		logStep("Navigate to contact details page by clicking emaillink on addcontact page");
	    test.clkemaillinkoncontactpage();
	   
	    logStep("click on delete contact button ");
	    test.clkdeletecontact();
	    
	    test.acceptDeleteAlert();
	    
	    logStep("Validate delete page after refresh delete persist");
	    driver.navigate().refresh();
	    
	    
	    
	    logPass("Alert is apper while Deleting contact");
	    
	    
	    
	
	}
	
	@Test(priority=3)
	public void Refreshpageafterdelete()
	{
		logStep("Test start : check the delete confirmation alert");
		DeleteContactFunctionality test=new DeleteContactFunctionality(driver);
		logStep("login into system");
		test.etremailforLogin("sana@gmail.com");
		test.etrpassword("Sana@123");
		test.submitbtnLogin();
		
		 String emailToDelete = "delete3@gmail.com";
		/*
		Assert.assertTrue(test.isContactPresent(emailToDelete),
                "Contact not present before deletion!");
                */

		
		logStep("Navigate to contact details page by clicking emaillink on addcontact page");
	    test.clkemaillinkoncontactpage();
	   
	    logStep("click on delete contact button ");
	    test.clkdeletecontact();
	    
	    test.acceptDeleteAlert();
	    
	    logStep("Validate delete page after refresh delete persist");
	    driver.navigate().refresh();
	    
	    Assert.assertTrue(test.isContactPresent(emailToDelete),"Deleted contact reappeared after refresh!");
	    
	    logPass("Deleted contact is not appear after refresh");
	    
	    
	    
	
	}
	
	
	
	
	
	
}

package tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.SessionAndNavigation;

public class SessionAndNavigationTest extends BaseTest {

	@Test(priority=1)
	public void logoutredirectTologinpage() 
	{
		logStep("Test start : after logout redirect to login page");
		SessionAndNavigation test=new SessionAndNavigation(driver);
	
		logStep("Login into system");
		test.etremail("sana@gmail.com");
		test.etrpassword("Sana@123");
		test.submitbtn();

		logStep("click logout button");
		test.clklogout();
		
		boolean isRedirected=test.isLoginPageDisplayed();
		
		if(isRedirected)
		{
			logPass("After logout redirect to login page!");
		}
		else
		{
			logFail("User not redirect to login page after logout!");
		}
	
		Assert.assertTrue(test.isLoginPageDisplayed(),"User not redirected to login page after logout");
	
		
	}
	
	
	@Test(priority=2)
	public void refreshthebrowser() throws InterruptedException
	{
		logStep("Test start : after logout redirect to login page");
		SessionAndNavigation test=new SessionAndNavigation(driver);
		logStep("Login into system");
		test.etremail("sana@gmail.com");
		test.etrpassword("Sana@123");
		test.submitbtn();
		
		logStep("click refresh");
		Thread.sleep(1000);
		driver.navigate().refresh();
		
		boolean Remainsincontactlist=test.isLogoutButtonVisible();
		
		if(Remainsincontactlist)
		{
			logPass("Contact list remains; user stays logged in. ");
		}
		else
		{
			logFail(" user not stays logged in. ");
		}
		
		Assert.assertTrue(test.isLogoutButtonVisible(),"User session lost after refresh!");
	}
	
	@Test(priority = 3)
	    public void verifyLoginRequiredForContactList() {
              
	        driver.get("https://thinking-tester-contact-list.herokuapp.com/contactList");

	        SessionAndNavigation test = new SessionAndNavigation(driver);
	        
	        boolean isRemains=test.isLoginPageDisplayed();
	        
	        if(isRemains)
			{
				logPass(" Redirected to login page.");
			}
			else
			{
				logFail("User accessed contact list without login!");
			}
	        
	        Assert.assertTrue(test.isLoginPageDisplayed(),
	                "User accessed contact list without login!");
	    }

	
	 @Test(priority = 4)
	    public void verifyBackButtonAfterLogout() {

	        SessionAndNavigation test = new SessionAndNavigation(driver);

	        test.etremail("sana@gmail.com");
	        test.etrpassword("Sana@123");
	        test.submitbtn();

	        test.clklogout();

	        // simulate browser back
	        driver.navigate().back();
	         
	      boolean loginpage=  test.isLoginPageDisplayed();
	      
	      if(loginpage)
	      {
	    	  logPass("Remains on login page; session is invalidated.");
	      }
	      else
	      {
	    	  logFail("User was able to go back to contact list after logout!");
	      }
	      
	        Assert.assertTrue(test.isLoginPageDisplayed(),
	                "User was able to go back to contact list after logout!");
	        
	        
	 }
	    
	}
	
	
	
	
	
	


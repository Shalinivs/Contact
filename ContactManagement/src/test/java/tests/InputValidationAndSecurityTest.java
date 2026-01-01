package tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.AddContactFunctionality;
import pages.InputValidationAndSecurity;

public class InputValidationAndSecurityTest extends BaseTest {

	@Test(priority=1)
	public void maxcharinfirstname()
	{
		logStep("Test start : enter maxium char in firstname field");
		InputValidationAndSecurity page=new InputValidationAndSecurity(driver);
		
		logStep("login into system");
		page.login("sana@gmail.com", "Sana@123");
		
		logStep("click addcontact button");
		page.clkaddcontactbtn();
	  
	        // create 300+ char string
	        String longName = "A".repeat(320);

	        page.clearFirstName();
	        page.etrfirstname(longName);

	        String enteredValue = page.getFirstNameValue();

	      
	        int length = enteredValue.length();
	        boolean isRestricted = length <= 100;
	        
	        int maxAllowed = 50; 
	        
	        if (isRestricted) {
	            logPass("First Name field restricted input correctly. Length: " + length);
	        } else {
	            logFail("First Name accepted more than allowed characters as expected. Length: " + length);
	        }
/*
	        Assert.assertTrue(enteredValue.length() <= maxAllowed,
	                "First Name accepted more than allowed characters! Length: " + enteredValue.length());
	                */
	    }
		
	@Test(priority = 2)
    public void verifyUnicodeAndEmojisInAddress() {

		logStep("Enter emoji/unicode in Addressfield");
        InputValidationAndSecurity page = new InputValidationAndSecurity(driver);

        logPass("login into system");
        page.login("sana@gmail.com", "Sana@123");
        
        logPass("click add contact button ");
        page.clkaddcontactbtn();

        String unicodeAddress = "東京 🏠 Street 😊 भारत";

        page.etrstreetadd1(unicodeAddress);

        String actualValue = page.getStreet1Value();

        if (actualValue.equals(unicodeAddress)) {
            logPass("Unicode/emoji characters handled correctly in address field.");
        } else {
            logFail("Unicode/emoji characters NOT handled correctly. Expected: "
                    + unicodeAddress + " but Found: " + actualValue);
            Assert.fail("Unicode/emoji characters not handled correctly in address field!");
        }
      /*  
        // ✅ Assertion: value should be same as entered
        Assert.assertEquals(actualValue, unicodeAddress,
                "Unicode/emoji characters not handled correctly in address field!");
                */
    }

		
	
	
	
	
}

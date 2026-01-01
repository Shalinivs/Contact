package tests;

import org.testng.annotations.Test;

import base.BaseTest;
import pages.SignUpfunction;
import utilities.DataProviderSignup;
import utilities.DataProvidersLogin;

public class SignUpTest2 extends BaseTest{
	
	@Test(dataProvider = "SignUpData", dataProviderClass = DataProviderSignup.class)
	public void SignupTest(
	        String testname,
	        String firstname,
	        String lastname,
	        String email,
	        String password,
	        String expectedresult) {

	    logStep("Test started : " + testname);

	    SignUpfunction sign = new SignUpfunction(driver);

	    logStep("click signup button");
	    sign.clksignupbtn();

	    logStep("enter firstname");
	    sign.etrfirstname(firstname);
	    logStep("enter lastname");
	    sign.etrlastname(lastname);
	    logStep("enter email");
	    sign.etremail(email);
	    logStep("enter password");
	    sign.etrpassword(password);

	    logStep("click submit button");
	    sign.clksubmitbtn();

	    String errormsg = sign.errormessage();

	    if (expectedresult.equalsIgnoreCase("Success")) {

	        if (errormsg == null || errormsg.trim().isEmpty()) {
	            logPass("Signup successful");
	        } else {
	            logFail("Signup failed: " + errormsg);
	        }

	    } else {

	        if (errormsg != null && !errormsg.trim().isEmpty()) {
	            logPass("Expected error displayed: " + errormsg);
	        } else {
	            logFail("Expected error but signup succeeded");
	        }
	    }
	}
}

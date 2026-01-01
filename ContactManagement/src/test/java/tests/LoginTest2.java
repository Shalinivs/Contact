package tests;

import java.time.Duration;

import org.testng.annotations.Test;

import base.BaseTest;
import pages.Loginfunction;
import utilities.DataProvidersLogin;

public class LoginTest2 extends BaseTest{
	
	
 @Test(dataProvider = "LoginData", dataProviderClass = DataProvidersLogin.class)
public void LoginTest(String testname,String email,String password,String expectedResult)	
{
	logStep("Test started : " +testname);
	
	Loginfunction login=new Loginfunction(driver);
	
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
	
	
	logStep("Enter email" +email);
	login.etremail(email);
	
	logStep("Enter password " +password);
	login.etrpassword(password);
	
	logStep(" Click submit button " );
	login.submitbtn();
	
	String errormsg=login.geterror();
	
	if(expectedResult.equalsIgnoreCase("Success"))
	{
		 if (errormsg == null || errormsg.trim().isEmpty()) 
	{
		logPass("Login Success");
	}
	else
	{
		logFail("Login failed " +errormsg);
	}
		
		
	
		 if (errormsg != null && !errormsg.trim().isEmpty()) 
		{
			logPass("Expected error " +errormsg);
		}
		else
		{
			logFail("Unexpected login success");
		}
	
	
	
	
	
	
	
	
}

}
}

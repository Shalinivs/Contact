package pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class AddContactFunctionality {

	WebDriver driver;
	
	
	public AddContactFunctionality(WebDriver driver)
	{
		this.driver=driver;
	}
	
	By Emailfield=By.xpath("//input[@id='email']");
	By Passwordfield=By.xpath("//input[@id='password']");
	By Submitbtn=By.xpath("//button[@id='submit']");
	
	By Addcontactbtn=By.xpath("//button[@id='add-contact']");
	By firstnamefield=By.id("firstName");
	By lastnamefield=By.xpath("//input[@id='lastName']");
	By DOBfield=By.xpath("//input[@id='birthdate']");
	By emailfield=By.xpath("//input[@id='email']");
	By phonefield=By.xpath("//input[@id='phone']");
	By streetadd1field=By.xpath("//input[@id='street1']");
	By streetadd2field=By.xpath("//input[@id='street2']");
	By cityfield=By.xpath("//input[@id='city']");
	By statefield=By.xpath("//input[@id='stateProvince']");
	By codefield=By.xpath("//input[@id='postalCode']");
	By countryfield=By.xpath("//input[@id='country']");
	By submitbtn=By.xpath("//button[@id='submit']");
	By errormsg=By.xpath("//span[@id='error']");
	
	
	
	public void etremailforLogin(String email)
	{
		WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(20));
		wait.until(ExpectedConditions.visibilityOfElementLocated(Emailfield))
        .sendKeys(email);
		
		
	}
	
	public void etrpassword(String password)
	{
		WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(20));
		driver.findElement(Passwordfield).sendKeys(password);
		
	}
	
	public void submitbtnLogin()
	{
		WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(20));
		driver.findElement(Submitbtn).click();
		
	}

	public void clkaddcontactbtn()
	{
		WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(20));
		WebElement addcontact=wait.until(ExpectedConditions.visibilityOfElementLocated(Addcontactbtn));

		driver.findElement(Addcontactbtn).click();
	}
	
	public void etrfirstname(String Fname)
	{
		WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(20));
		WebElement firstName = wait.until(ExpectedConditions.visibilityOfElementLocated(firstnamefield));
			firstName.sendKeys(Fname);
	}
	
	public void etrlastname(String Lname)
	{
		WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(20));
		driver.findElement(lastnamefield).sendKeys(Lname);
	}
	
	public void etrDOB(String DOB)
	{
		WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(20));
		driver.findElement(DOBfield).sendKeys(DOB);
	}
	
	public void etremail(String email)
	{
		WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(20));
		driver.findElement(emailfield).sendKeys(email);
	}
	
	public void etrphone(String phone)
	{
		WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(20));
		driver.findElement(phonefield).sendKeys(phone);
	}
	
	public void etrstreetadd1(String add1)
	{
		WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(20));
		driver.findElement(streetadd1field).sendKeys(add1);
	}
	
	public void etrstreetadd2(String add2)
	{
		WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(20));
		driver.findElement(streetadd2field).sendKeys(add2);
	}
	
	public void etrcity(String city)
	{
		WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(20));
		driver.findElement(cityfield).sendKeys(city);
	}
	
	public void etrstate(String state)
	{
		WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(20));
		driver.findElement(statefield).sendKeys(state);
	}
	
	public void etrcode(String code)
	{
		WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(20));
		driver.findElement(codefield).sendKeys(code);
	}
	
	public void etrcountry(String country)
	{
		WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(20));
		driver.findElement(countryfield).sendKeys(country);
	}
	
	public void clksubmitbtn()
	{
		// WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(20));
		driver.findElement(submitbtn).click();
	}
	
	
	public String errormsg()
	{
		WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(20));
		try {
		WebElement error=wait.until(ExpectedConditions.visibilityOfElementLocated(errormsg));
		
		return error.getText();
	}catch(TimeoutException e) {
		return null;
	}
		
	}
		/*
	public String errormsg() {
	    try {
	        return driver.findElement(errormsg).getText();
	    } catch (Exception e) {
	        return null;
	    }
	}

*/
	
	
	
	
	public boolean isFormCleared()
	{
	    return driver.findElement(firstnamefield).getAttribute("value").isEmpty();
	}
	
	public void waitforaddcontactform()
	{
		WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(10));
		
		wait.until(ExpectedConditions.visibilityOfElementLocated(firstnamefield));
		
	}
	
	public boolean iserrormsgDisplayed() {
	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	    try {
	        wait.until(ExpectedConditions.visibilityOfElementLocated(errormsg));
	        return true;
	    } catch (Exception e) {
	        return false;
	    }
	}
}
	
	
	
	
	
	
	


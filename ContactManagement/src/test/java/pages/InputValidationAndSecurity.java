package pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class InputValidationAndSecurity {

	WebDriver driver;
	
	public InputValidationAndSecurity(WebDriver driver)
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
	
	By toastmsg=By.xpath("//span[@id='error']");
	
	public void login(String email,String password)
	{
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
        wait.until(ExpectedConditions.visibilityOfElementLocated(Emailfield)).sendKeys(email);
        driver.findElement(Passwordfield).sendKeys(password);
        driver.findElement(Submitbtn).click();
	}
	
	public void clkaddcontactbtn()
	{
		WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(20));
		WebElement addcontact=wait.until(ExpectedConditions.visibilityOfElementLocated(Addcontactbtn));

		driver.findElement(Addcontactbtn).click();
	}
	
	public void clearFirstName()
	{
	    driver.findElement(firstnamefield).clear();
	}

	public String getFirstNameValue() 
	{
	    return driver.findElement(firstnamefield).getAttribute("value");
	}
	
	public void etrfirstname(String Fname)
	{
		WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(20));
		WebElement firstName = wait.until(ExpectedConditions.visibilityOfElementLocated(firstnamefield));
			firstName.sendKeys(Fname);
	}
	
	public void etrstreetadd1(String add1)
	{
		WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(20));
		driver.findElement(streetadd1field).sendKeys(add1);
	}
	
	public String getStreet1Value() 
	{
	    return driver.findElement(streetadd1field).getAttribute("value");
	}
	
	
	
	
	
}

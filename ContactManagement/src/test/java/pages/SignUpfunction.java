package pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class SignUpfunction {

	WebDriver driver;
	
	public SignUpfunction(WebDriver driver)
	{
		this.driver=driver;
	}
	
	By Signupbtn=By.xpath("//button[@id='signup']");
	By Firstnamefield=By.xpath("//input[@id='firstName']");
	By Lastnamefield=By.xpath("//input[@id='lastName']");
	By Emailfield=By.xpath("//input[@id='email']");
	By Passwordfield=By.xpath("//input[@id='password']");
	By Submitbtn=By.xpath("//button[@id='submit']");
	By error=By.xpath("//span[@id='error']");
	
	
	public void clksignupbtn()
	{
		WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(20));
		driver.findElement(Signupbtn).click();
	}
	
	public void etrfirstname(String firstname)
	{
		driver.findElement(Firstnamefield).sendKeys(firstname);
	}
	
	public void etrlastname(String lastname)
	{
		driver.findElement(Lastnamefield).sendKeys(lastname);
	}
	
	public void etremail(String email)
	{
		driver.findElement(Emailfield).sendKeys(email);
	}
	
	public void etrpassword(String password)
	{
		driver.findElement(Passwordfield).sendKeys(password);
	}
	
	public void clksubmitbtn()
	{
		driver.findElement(Submitbtn).click();
	}
	
	public String errormessage()
	{
		WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(15));
		try {
		WebElement geterror=wait.until(ExpectedConditions.visibilityOfElementLocated(error));
		
		return geterror.getText();
		}catch(TimeoutException e) {
			return null;
		}
	}
	
	
	
	
	
}

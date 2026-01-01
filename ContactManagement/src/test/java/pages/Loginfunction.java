package pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Loginfunction {

	WebDriver driver;
	
	public Loginfunction(WebDriver driver)
	{
		this.driver=driver;
	}
	
	By Emailfield=By.xpath("//input[@id='email']");
	By Passwordfield=By.xpath("//input[@id='password']");
	By Submitbtn=By.xpath("//button[@id='submit']");
	By error=By.xpath("//span[@id='error']");
	
	
	
	public void etremail(String email)
	{
		WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(20));
		driver.findElement(Emailfield).sendKeys(email);
		
	}
	
	public void etrpassword(String password)
	{
		WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(20));
		driver.findElement(Passwordfield).sendKeys(password);
		
	}
	
	public void submitbtn()
	{
		WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(20));
		driver.findElement(Submitbtn).click();
		
	}
	
	public String geterror()
	{
		WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(20));
		try {
		WebElement geterror=wait.until(ExpectedConditions.visibilityOfElementLocated(error));
		return geterror.getText();
		}catch(TimeoutException e) {
			return null;
		}
	}
	
}

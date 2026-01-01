package pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class SessionAndNavigation {

	WebDriver driver;
	
	public SessionAndNavigation(WebDriver driver)
	{
		this.driver=driver;
	}
	
	
	By Emailfield=By.xpath("//input[@id='email']");
	By Passwordfield=By.xpath("//input[@id='password']");
	By Submitbtn=By.xpath("//button[@id='submit']");
	
	By logoutbtn=By.xpath("(//button[normalize-space()='Logout'])[1]");
	
	
	public void etremail(String email)
	{
		WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(20));
		wait.until(ExpectedConditions.visibilityOfElementLocated(Emailfield)).sendKeys(email);
    
		//driver.findElement(Emailfield).sendKeys(email);
		
	}
	
	public void etrpassword(String password)
	{
		WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(20));
		wait.until(ExpectedConditions.visibilityOfElementLocated(Passwordfield)).sendKeys(password);
		//driver.findElement(Passwordfield).sendKeys(password);
		
	}
	
	public void submitbtn()
	{
		WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(30));
		wait.until(ExpectedConditions.visibilityOfElementLocated(Submitbtn)).click();		
	}
	
	public void clklogout()
	{
		WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(20));
		wait.until(ExpectedConditions.visibilityOfElementLocated(logoutbtn)).click();		

		//driver.findElement(logoutbtn).click();
	}
	
	public boolean isLoginPageDisplayed() {
	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	    try {
	        wait.until(ExpectedConditions.visibilityOfElementLocated(Emailfield));
	        return true;
	    } catch (Exception e) {
	        return false;
	    }
	}

	public boolean isLogoutButtonVisible() 
	{
		WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(20));
		try {
		wait.until(ExpectedConditions.visibilityOfElementLocated(logoutbtn));
		return true;
	}catch(Exception e) {
		return false;
		
	}
	
	}
	
}

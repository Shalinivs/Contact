package pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class EditContactFunctionality {

	
	WebDriver driver;
	
	public EditContactFunctionality(WebDriver driver)
	{
		this.driver=driver;
	}
	
	
	By Emailfield=By.xpath("//input[@id='email']");
	By Passwordfield=By.xpath("//input[@id='password']");
	By Submitbtn=By.xpath("//button[@id='submit']");
	
	By Clkemailonaddcontactpage=By.xpath("//tr[@class='contactTableBodyRow']//td[4]");
	By editcontact=By.xpath("(//button[normalize-space()='Edit Contact'])[1]");
	By emailfieldoneditpage=By.id("email");
	By phonefieldoneditpage=By.xpath("//input[@id='phone']");
	By submitbtnoneditpage=By.xpath("//button[@id='submit']");
	
	By emailinList=By.xpath("//tr[@class='contactTableBodyRow']//td[4]");
	By phoneinList=By.xpath("//tr[@class='contactTableBodyRow']//td[5]");
	
	By lastnamefield=By.xpath("//input[@id='lastName']");
	By errormsg=By.xpath("//span[@id='error']");
	
	By deletecontact=By.xpath("//button[@id='delete']");
	By returncontactlist=By.xpath("//button[@id='return']");
	
	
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
	
	public void clkemaillinkoncontactpage()
	{
		WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(20));
		wait.until(ExpectedConditions.visibilityOfElementLocated(Clkemailonaddcontactpage)).click();
		//driver.findElement(Clkemailonaddcontactpage).click();
	}
	
	public void clkeditcontact()
	{
		WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(20));
		wait.until(ExpectedConditions.visibilityOfElementLocated(editcontact)).click();
		//driver.findElement(editcontact).click();
	}
	
	
	public String getemailvalue()
	{
		WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(20));
		return driver.findElement(emailfieldoneditpage).getAttribute("value");
	}
	
	public String getphonevalue()
	{
		WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(20));
		return driver.findElement(phonefieldoneditpage).getAttribute("value");
	}
	
	
	public void editemail(String email)
	{
		WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(20));
		WebElement e1=driver.findElement(emailfieldoneditpage);
		e1.click();
		e1.sendKeys(Keys.CONTROL+ "a");
		e1.sendKeys(Keys.DELETE);
		e1.sendKeys(email);
		
	}
	
	public void editphone(String phone)
	{
		WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(20));
		WebElement p1=driver.findElement(phonefieldoneditpage);
		p1.click();
		p1.sendKeys(Keys.CONTROL+ "a");
		p1.sendKeys(Keys.DELETE);
		p1.sendKeys(phone);
		
	}
	
	public void clksubmitbtnonedit()
	{
		WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(10));
		wait.until(ExpectedConditions.visibilityOfElementLocated(submitbtnoneditpage)).click();
	}
	
	public String reademailinList()
	{
		WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(10));
		return driver.findElement(emailinList).getText();
	}
	
	public String readphonenoinList()
	{
		WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(10));
		return driver.findElement(phoneinList).getText();
	}
	
	public void clklastname()
	{
		WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(10));
		WebElement L1=driver.findElement(lastnamefield);
		L1.click();
		L1.sendKeys(Keys.CONTROL+ "a");
		L1.sendKeys(Keys.DELETE);
	}
	
	public String geterrormsg()
	{
		WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(10));
		try {
		WebElement error=wait.until(ExpectedConditions.visibilityOfElementLocated(errormsg));
		
		return error.getText();
		}catch(TimeoutException e) {
			return null;
		}
			
		
	}
	
	
	
	
	
}

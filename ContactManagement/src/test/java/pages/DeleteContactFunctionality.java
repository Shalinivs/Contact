package pages;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class DeleteContactFunctionality {

	WebDriver driver;
	
	
	public DeleteContactFunctionality(WebDriver driver)
	{
		this.driver=driver;
	}
	
	By Emailfield=By.xpath("//input[@id='email']");
	By Passwordfield=By.xpath("//input[@id='password']");
	By Submitbtn=By.xpath("//button[@id='submit']");
	
	By Clkemailonaddcontactpage=By.xpath("//tr[@class='contactTableBodyRow']//td[4]");
	By editcontact=By.xpath("(//button[normalize-space()='Edit Contact'])[1]");
	
	By deletecontact=By.xpath("//button[@id='delete']");
	
	By emailList = By.xpath("//tr[@class='contactTableBodyRow']//td[4]");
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
	
	public void clkdeletecontact()
	{
		WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(20));
		wait.until(ExpectedConditions.visibilityOfElementLocated(deletecontact)).click();
		//driver.findElement(editcontact).click();
	}
	
	public void acceptDeleteAlert() 
	{
		WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(20));
        wait.until(ExpectedConditions.alertIsPresent());
        driver.switchTo().alert().accept();
    }
	
	public boolean isContactPresent(String email) 
	{
		WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(10));
        List<WebElement> emails = driver.findElements(emailList);
        return emails.stream().anyMatch(e -> e.getText().equalsIgnoreCase(email));
    }
	
	
	public void waitUntilContactDeleted(String email) 
	{
		WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(10));

        wait.until(driver ->driver.findElements(emailList).stream().noneMatch(e -> e.getText().equalsIgnoreCase(email)));
            
    }
	
	
	
}

package pages;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class UIAndResponsiveness {

WebDriver driver;
	
	public UIAndResponsiveness(WebDriver driver)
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
	
	
	
	 public void login(String email, String password) {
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
	
	public boolean areAddContactFieldsDisplayed() 
	{
        return driver.findElement(firstnamefield).isDisplayed()
                && driver.findElement(lastnamefield).isDisplayed()
                && driver.findElement(DOBfield).isDisplayed()
                && driver.findElement(emailfield).isDisplayed()
                && driver.findElement(phonefield).isDisplayed()
                && driver.findElement(streetadd1field).isDisplayed()
                && driver.findElement(streetadd2field).isDisplayed()
                && driver.findElement(cityfield).isDisplayed()
                && driver.findElement(statefield).isDisplayed()
                && driver.findElement(codefield).isDisplayed()
                && driver.findElement(countryfield).isDisplayed()
                && driver.findElement(submitbtn).isDisplayed();
    }
	
	   public boolean areFieldsAlignedVertically()
	    {
        List<WebElement> fields = List.of(
                driver.findElement(firstnamefield),
                driver.findElement(lastnamefield),
                driver.findElement(DOBfield),
                driver.findElement(emailfield),
                driver.findElement(phonefield),
                driver.findElement(streetadd1field),
                driver.findElement(streetadd2field),
                driver.findElement(cityfield),
                driver.findElement(statefield),
                driver.findElement(codefield),
                driver.findElement(countryfield));
                
        int x = fields.get(0).getLocation().getX();
        for (WebElement field : fields) {
            if (field.getLocation().getX() != x) {
                return false;
            }
        }
        return true;
	}
	   
	   public boolean isToastMessageDisplayed() {
	        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	        try {
	            return wait.until(ExpectedConditions.visibilityOfElementLocated(toastmsg)).isDisplayed();
	        } catch (Exception e) {
	            return false;
	        }
	    }
      
	
	
}

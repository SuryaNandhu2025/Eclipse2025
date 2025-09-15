package PagePackage;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

public class FatizRegisterPage {
	
	WebDriver driver;
	
	
	WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	By firstnamelink = By.xpath("//input[@name='customer[first_name]']");
	By lastnamelink  = By.xpath("//input[@id='LastName']");
	By emaillink =  By.xpath("//input[@type='email']");
	By passwordlink = By.xpath("//input[@type='password']");
	By createsubmit = By.xpath("//input[@type='submit']");
	
	
	public FatizRegisterPage(WebDriver driver)
	{
		this.driver = driver;
	}
	
	public void setRegisterValues(String firstname, String lastname,String emailreg, String passreg)
	{
	    
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.findElement(firstnamelink).sendKeys(firstname);
		driver.findElement(lastnamelink).sendKeys(lastname);
		driver.findElement(emaillink).sendKeys(emailreg);
		driver.findElement(passwordlink).sendKeys(passreg);
		
		
	}
	
	public void createSubmitbutton()
	{    
		driver.findElement(createsubmit).click();
	}

}

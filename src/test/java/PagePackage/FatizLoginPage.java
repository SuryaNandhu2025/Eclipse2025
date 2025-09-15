package PagePackage;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;

public class FatizLoginPage {
	
	WebDriver driver;
	
	By emailField = By.id("CustomerEmail");
	By passwordField = By.id("CustomerPassword");
	By forgotpasswordlink = By.id("RecoverPassword");
	By signinsubmit = By.xpath("//*[@id=\"customer_login\"]/p[1]/button");
	By customeregisterlink = By.id("customer_register_link");			


	public FatizLoginPage(WebDriver driver)
	
   {
	 this.driver=driver;
	
   }
	
	
	public void setvalues(String email,String password)
	{
		driver.findElement(emailField).sendKeys(email);
		driver.findElement(passwordField).sendKeys(password);
	}
	
	public void forgotpass()
	{
		driver.findElement(forgotpasswordlink).click();
		driver.navigate().back();
	}
	
	
	public void clicksignin()
	{
		driver.findElement(signinsubmit).click();
	}
	
	
	public void customerlink()
	{
		driver.findElement(customeregisterlink).click();
		driver.navigate().back();
	
	}

}




































package PagePackage;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class FatizCartCheckoutPage {
	
	WebDriver driver;
	
	By checkoutCartlink = By.xpath("//*[@id=\"CartPageForm\"]/div/div[2]/div[5]/button");
	
	
	//Address checkout field
	
	By cityCheckout = By.xpath("//*[@id=\"city\"]");
	By fullnameCheckout = By.xpath("//*[@id=\"name\"]");
	By housenoCheckout = By.xpath("//*[@id=\"line1\"]");
	By areaCheckoutfield = By.xpath("//*[@id=\"line2\"]");
	By continuebutton1Checkout = By.xpath("//*[@id=\"bottom-cta\"]/div[2]/button");
	
	public FatizCartCheckoutPage(WebDriver driver)
	{
		this.driver = driver;
		
	}
	
	public void carticonCheckout()
	{
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.findElement(checkoutCartlink).click();
		
	}
	
	public void addresscheckout(String pincode, String city, String fname, String housenumber, String area)
	{
	
		driver.findElement(cityCheckout).sendKeys(city);
		driver.findElement(fullnameCheckout).sendKeys(fname);
		driver.findElement(housenoCheckout).sendKeys(housenumber);
		driver.findElement(areaCheckoutfield).sendKeys(area);
		driver.findElement(continuebutton1Checkout).click();
		driver.navigate().back();
	}
}

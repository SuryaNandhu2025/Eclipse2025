package PagePackage;

import org.openqa.selenium.By;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;

public class FatizHomePage {
	
	WebDriver driver;
	

	
	//Shop collection image links section 1
	
	By firimg = By.xpath("//*[@id=\"Slideshow-template--16853776138456__16469227838577dd08\"]/div/div/div[2]/a");
	By img1Sec1Link = By.xpath("//*[@id=\"shopify-section-template--16853776138456__text_and_image_aBQ3md\"]/div/div/div/div[2]/div/a/div/img");
	By explorenowlink = By.xpath("//*[@id=\"shopify-section-template--16853776138456__text_and_image_aBQ3md\"]/div/div/div/div[1]/div[3]/a");
	
	//Shop collection image links section 2
	
	By img1Sec2Link = By.xpath("//*[@id=\"shopify-section-template--16853776138456__f9e2c546-47b2-4df3-8dd6-5784802ec927\"]/div/div/div[1]/a");
	By img2Sec2Link = By.xpath("//*[@id=\"shopify-section-template--16853776138456__f9e2c546-47b2-4df3-8dd6-5784802ec927\"]/div/div/div[2]/a");
	By img3Sec2Link = By.xpath("//*[@id=\"shopify-section-template--16853776138456__f9e2c546-47b2-4df3-8dd6-5784802ec927\"]/div/div/div[3]/a");
	By img4Sec2Link = By.xpath("//*[@id=\"shopify-section-template--16853776138456__f9e2c546-47b2-4df3-8dd6-5784802ec927\"]/div/div/div[4]/a");
	
    //Shop Collection image links section 3
	
	By img1Sec3Link = By.xpath("//*[@id=\"shopify-section-template--16853776138456__8065e2d6-6e79-4e06-873a-50ff2746df81\"]/div/div/div/div/div[1]/div");
	By shopnowLink  = By.xpath("//*[@id=\"shopify-section-template--16853776138456__8065e2d6-6e79-4e06-873a-50ff2746df81\"]/div/div/div/div/div[1]/div/div[2]/div/a");
	By img2Sec3Link = By.xpath("//*[@id=\"shopify-section-template--16853776138456__8065e2d6-6e79-4e06-873a-50ff2746df81\"]/div/div/div/div/div[2]/div");
	By shopnow1Link = By.xpath("//*[@id=\"shopify-section-template--16853776138456__8065e2d6-6e79-4e06-873a-50ff2746df81\"]/div/div/div/div/div[2]/div/div[2]/div/a");
	
	
	//New Arrival collection image links section 4
	By img1Sec4Link = By.xpath("//*[@id=\"shopify-section-template--16853776138456__6725cf35-25a5-4598-b427-a54ea081b887\"]/div/div/div[2]/div/div/div[6]/a[1]/img");
	By img2Sec4Link = By.xpath("//*[@id=\"shopify-section-template--16853776138456__6725cf35-25a5-4598-b427-a54ea081b887\"]/div/div/div[2]/div/div/div[1]/a[1]/img");
	By img3Sec4Link = By.xpath("//*[@id=\"shopify-section-template--16853776138456__6725cf35-25a5-4598-b427-a54ea081b887\"]/div/div/div[2]/div/div/div[2]/a[1]/img");
	
	By booknowlink = By.xpath("//*[@id=\"shopify-section-template--16853776138456__8f9fafae-60ec-45bb-bef6-685c8b35f479\"]/div[1]/div[2]/div/div/div/div/a");
	
	//Best Seller Collection image links section 5
	By img1Sec5Link = By.xpath("//*[@id=\"shopify-section-template--16853776138456__ddbd1ea5-222c-4a32-afd4-f18f219f998c\"]/div/div/div[2]/div/div/div[20]/a[1]/img");
	By img2Sec5Link = By.xpath("//*[@id=\"shopify-section-template--16853776138456__ddbd1ea5-222c-4a32-afd4-f18f219f998c\"]/div/div/div[2]/div/div/div[21]/a[1]/img");
	By img3Sec5Link = By.xpath("//*[@id=\"shopify-section-template--16853776138456__ddbd1ea5-222c-4a32-afd4-f18f219f998c\"]/div/div/div[2]/div/div/div[1]/a[1]/img");
	By img4Sec5Link = By.xpath("//*[@id=\"shopify-section-template--16853776138456__ddbd1ea5-222c-4a32-afd4-f18f219f998c\"]/div/div/div[2]/div/div/div[2]/a[1]/img");
	By img5Sec5Link = By.xpath("//*[@id=\"shopify-section-template--16853776138456__ddbd1ea5-222c-4a32-afd4-f18f219f998c\"]/div/div/div[2]/div/div/div[3]/a[1]/img");
	
	
	//fatiz mailid and subscribe
	
	By contactemailfield = By.name("contact[email]");
	By subcsribefield    = By.xpath("//*[@id=\"newsletter-template--16853776138456__be5d9b26-cde9-4938-b187-fadf7a7a3259\"]/div[2]/div/button/span[1]");
	
    public FatizHomePage(WebDriver driver)
    {
    	this.driver = driver;
    	
    }

	public void scrollBy(int y)
	{
		JavascriptExecutor js = (JavascriptExecutor)driver;
		js.executeScript("window.scrollBy(arguments[0],arguments[1]);",0,y);
		
	}
	
	public void bodylinks()
	{
		
		driver.findElement(firimg).click();
		driver.navigate().back();
		
		scrollBy(1000);
		
		driver.findElement(img1Sec1Link).click();
		driver.navigate().back();
		
		driver.findElement(explorenowlink).click();
		driver.navigate().back();
		
		scrollBy(1000);
		
		driver.findElement(img1Sec2Link).click();
		driver.navigate().back();
		
		driver.findElement(img2Sec2Link).click();
		driver.navigate().back();
		
		driver.findElement(img3Sec2Link).click();
		driver.navigate().back();
		
		driver.findElement(img4Sec2Link).click();
		driver.navigate().back();
		
		scrollBy(1000);
		
		driver.findElement(img1Sec3Link).click();
		driver.navigate().back();
		scrollBy(1900);
		
		driver.findElement(shopnowLink).click();
		driver.navigate().back();
		scrollBy(1000);
		
		driver.findElement(img2Sec3Link).click();
		driver.navigate().back();
		scrollBy(1000);
		
		driver.findElement(shopnow1Link).click();
		driver.navigate().back();
		scrollBy(1000);
		
		driver.findElement(img1Sec4Link).click();
		driver.navigate().back();
		scrollBy(1000);
		
		driver.findElement(img2Sec4Link).click();
		driver.navigate().back();
		scrollBy(1000);
		
		driver.findElement(img3Sec4Link).click();
		driver.navigate().back();
		scrollBy(1000);
		
		driver.findElement(booknowlink).click();
		driver.navigate().back();
		scrollBy(1000);
		
		driver.findElement(img1Sec5Link).click();
		driver.navigate().back();
		scrollBy(2000);
		
		driver.findElement(img2Sec5Link).click();
		driver.navigate().back();
		scrollBy(2000);
		
		driver.findElement(img3Sec5Link).click();
		driver.navigate().back();
		scrollBy(2000);
		
		driver.findElement(img4Sec5Link).click();
		driver.navigate().back();
		scrollBy(2000);
		
		driver.findElement(img5Sec5Link).click();
		driver.navigate().back();
	  }
		
		public void signupandsave(String contactemail) 
		{
		scrollBy(4000);
		driver.findElement(contactemailfield).sendKeys(contactemail);
		driver.findElement(subcsribefield).click();
	     }
		
}			                                      
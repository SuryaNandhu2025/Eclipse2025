package PagePackage;

//import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;             

public class HeaderFooterPageClass {
	
    WebDriver driver;

    
    //header links   
    By homelink = By.xpath("//*[@id=\"SiteHeader\"]/div[1]/div[2]/ul/li[1]/a");
    By shoplink = By.xpath("//*[@id=\"SiteHeader\"]/div[1]/div[2]/ul/li[2]/a");
    By luxurypretlink = By.xpath("//*[@id=\"SiteHeader\"]/div[1]/div[2]/ul/li[3]/a");
    By readytoship = By.xpath("//*[@id=\"SiteHeader\"]/div[1]/div[2]/ul/li[4]/a");                          
    By bookanappointment = By.xpath("//*[@id=\"SiteHeader\"]/div[1]/div[2]/ul/li[5]/a");
    By contactus = By.xpath("//*[@id=\"SiteHeader\"]/div[1]/div[2]/ul/li[6]/a");
    
    //header search,login,cart 
    By searchlink = By.xpath("//div[@class='header-layout header-layout--center']/div[3]/div/div/a[2]"); 
    By loginlink = By.xpath("//div[@class='header-layout header-layout--center']/div[3]/div/div/a");
    By cartlink = By.xpath("//div[@class='header-layout header-layout--center']/div[3]/div/div/a[3]");
  
    
    //footer links
     By lehangalink = By.xpath("//*[@id=\"Footer-0330ebc6-830d-4cb3-a257-de038bbd50d5\"]/div/div/ul/li[1]/a");
     By sareelink = By.xpath("//*[@id=\"Footer-0330ebc6-830d-4cb3-a257-de038bbd50d5\"]/div/div/ul/li[2]/a");
     By termsofservicelink = By.xpath("//*[@id=\"Footer-0330ebc6-830d-4cb3-a257-de038bbd50d5\"]/div/div/ul/li[3]/a");
     By refundpolicylink = By.xpath("//*[@id=\"Footer-0330ebc6-830d-4cb3-a257-de038bbd50d5\"]/div/div/ul/li[4]/a");
     By bookconsultationlink = By.xpath("//*[@id=\"Footer-0330ebc6-830d-4cb3-a257-de038bbd50d5\"]/div/div/ul/li[5]/a");
     By sales24link = By.xpath("//*[@id=\"Footer-0330ebc6-830d-4cb3-a257-de038bbd50d5\"]/div/div/ul/li[6]/a");
     By newlink = By.xpath("//*[@id=\"Footer-0330ebc6-830d-4cb3-a257-de038bbd50d5\"]/div/div/ul/li[7]/a");
     By returnpolicylink = By.xpath("//*[@id=\"Footer-aca52eb8-aea8-4ef9-8056-e84c9557e00d\"]/div/div/ul/li[2]/a");
     By shippinglink = By.xpath("//*[@id=\"Footer-aca52eb8-aea8-4ef9-8056-e84c9557e00d\"]/div/div/ul/li[3]/a");
     By privacylink = By.xpath("//*[@id=\"Footer-aca52eb8-aea8-4ef9-8056-e84c9557e00d\"]/div/div/ul/li[4]/a");
     By contactlink = By.xpath("//*[@id=\"shopify-section-footer\"]/footer/div/div/div[4]/div/p");
     
     
     //socialmedia footer icons link
     By instagramlink = By.xpath("//*[@id=\"shopify-section-footer\"]/footer/div/div/div[1]/div/div/ul/li[1]/a/svg/path[2]");
     By facebooklink = By.xpath("//*[@id=\"shopify-section-footer\"]/footer/div/div/div[1]/div/div/ul/li[2]/a/svg/path");
     By yotubelink = By.xpath("//*[@id=\"shopify-section-footer\"]/footer/div/div/div[1]/div/div/ul/li[3]/a/svg/path");
     By pinterestlink = By.xpath("//*[@id=\"shopify-section-footer\"]/footer/div/div/div[1]/div/div/ul/li[4]/a/svg/path");
     By linkedinlink = By.xpath("//*[@id=\"shopify-section-footer\"]/footer/div/div/div[1]/div/div/ul/li[5]/a/svg/path");
     
     
     public HeaderFooterPageClass(WebDriver driver)
     {
    	 this.driver=driver;
     }
     
     public void loginlink()
     {
    	 driver.findElement(loginlink).click();
     }
     
    
     
     public void scroll()
     {
    	 JavascriptExecutor js =(JavascriptExecutor)driver;
    	 js.executeScript("window.scrollTo(0,document.body.scrollHeight)");
    	 
     }
     
     public void header1Links()
     {
    
    	
    	driver.findElement(homelink).click();
    		
    	driver.findElement(shoplink).click();
    	driver.navigate().back();
    	
    	driver.findElement(luxurypretlink).click();
    	driver.navigate().back();
    	
    	driver.findElement(readytoship).click();
    	driver.navigate().back();
    	
    	driver.findElement(bookanappointment).click();
    	driver.navigate().back();
    	
    	driver.findElement(contactus).click();
    	driver.navigate().back();
    	
  	 }
   
     
     public void searchField(String searchField)
     {
    	 driver.findElement(searchlink).sendKeys(searchField,Keys.ENTER);
    	 driver.navigate().back();
    	 
     }
     
    public void header2Links()
     {
    	 
    	driver.findElement(loginlink).click();
    	driver.navigate().back();
    	
    	driver.findElement(cartlink).click();
    	driver.navigate().back();
   
    	
     }
     
           
     public void footerlinks()
     {
    	 scroll();
    	 driver.findElement(lehangalink).click();
    	 driver.navigate().back();
    	 scroll();
    	 
    	 driver.findElement(sareelink).click();
    	 driver.navigate().back();
    	 scroll();
    	 
    	 driver.findElement(termsofservicelink).click();
    	 driver.navigate().back();
    	 scroll();
    	 
    	 driver.findElement(refundpolicylink).click();
    	 driver.navigate().back();
    	 scroll();
    	 
    	 driver.findElement(bookconsultationlink).click();
    	 driver.navigate().back();
    	 scroll();
    	 
    	 
    	 driver.findElement(sales24link).click();
    	 driver.navigate().back();
    	 scroll();
    	 
    	 driver.findElement(newlink).click();
    	 driver.navigate().back();
    	 scroll();
    	 
    	 driver.findElement(returnpolicylink).click();
    	 driver.navigate().back();
    	 scroll();
    	 
    	 driver.findElement(shippinglink).click();
    	 driver.navigate().back();     
    	 scroll();
    	 
    	 driver.findElement(privacylink).click();
    	 driver.navigate().back();
    	 scroll();
    	 
    	 driver.findElement(contactlink).click();
    	 scroll();
    	 
    	 driver.findElement(instagramlink).click();
    	 driver.navigate().back();
    	 scroll();
    	 
    	 driver.findElement(facebooklink).click();
    	 driver.navigate().back();
    	 scroll();
    	 
    	 driver.findElement(yotubelink).click();
    	 driver.navigate().back();
    	 scroll();
    	 
    	 driver.findElement(pinterestlink).click();
    	 driver.navigate().back();
    	 scroll();
    	 
    	 driver.findElement(linkedinlink).click();
    	 driver.navigate().back();
    
    	
     }
		
	}
     
     
     
     
     
     
    
   

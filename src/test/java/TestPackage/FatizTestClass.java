package TestPackage;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
//import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import PagePackage.FatizCartCheckoutPage;
import PagePackage.FatizHomePage;
import PagePackage.FatizLoginPage;
import PagePackage.FatizRegisterPage;
import PagePackage.HeaderFooterPageClass;

public class FatizTestClass {
	
	WebDriver driver;
	
	@BeforeTest
	public void chromeset()
	{
		driver = new ChromeDriver();
	}
    
	@BeforeMethod
	public void setup()
    {
		driver.get("https://www.fatiz.com/");
		driver.manage().window().maximize();
    }
	
    @Test(priority=1)
    public void headerfooterlinks()
    {
    	HeaderFooterPageClass headerfooter = new HeaderFooterPageClass(driver);
    	FatizHomePage cartaddfeaturedrops = new FatizHomePage(driver);
    	headerfooter.header1Links();    //check all links in header
    	headerfooter.searchField("kurta"); // search kurta on search field of homepage header
    	headerfooter.header2Links();  //check logo,login,cart links in header
    	//headerfooter.logolink();     // logo check
    	cartaddfeaturedrops.bodylinks();  // check all links in bodylinks
    	cartaddfeaturedrops.signupandsave("suryanandhu66@gmail.com");  // email & subscribe
    	headerfooter.footerlinks(); //check all footer links 
    }
    
    @Test(priority=2)
    
    public void registerpage()
    {
    FatizLoginPage createacc = new FatizLoginPage(driver);
    FatizRegisterPage registerpage = new FatizRegisterPage(driver);
    HeaderFooterPageClass loginnlink = new HeaderFooterPageClass(driver);
    loginnlink.loginlink();
    createacc.customerlink();
    registerpage.setRegisterValues("Surya", "Nair", "surya59@gmail.com", "nandhu");
    registerpage.createSubmitbutton();
    }
    
    
    @Test(priority=3)
    
    public void testloginpage() throws InterruptedException
    {
    HeaderFooterPageClass Headerf = new HeaderFooterPageClass(driver);
    FatizLoginPage loginpage = new FatizLoginPage(driver);
    Headerf.loginlink();;
    loginpage.setvalues("surya59@gmail.com", "nandhu");
    loginpage.clicksignin();
    Thread.sleep(30000);
    }
    
    @Test(priority=4)
    
    public void checkoutPage()
    {
    	FatizCartCheckoutPage checkout = new FatizCartCheckoutPage(driver);
    	HeaderFooterPageClass Hfooter = new HeaderFooterPageClass(driver);
    	Hfooter.loginlink();
    	checkout.addresscheckout("695018", "Trivandrum", "Surya", "52", "pappanamcode");
    
    }
  
}

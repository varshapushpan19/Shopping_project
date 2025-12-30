package Test_package;

import org.testng.Assert;
import org.testng.annotations.Test;

import Base_package.Base_class;
import Page_package.HomePage;

public class HomePageTest extends Base_class
{

	 @Test(priority = 1)
	    public void titleVerificationTest() 
	 {

	        HomePage homePage = new HomePage(driver);
			String actualTitle= homePage.getTitle();
			
			Assert.assertTrue(actualTitle.contains("Womancart"),"title validation failed");
			
			System.out.println("Title validation passed");

     }
	 @Test(priority = 2)
	    public void skinCareCleansersTest() 
	 {

	        HomePage homePage = new HomePage(driver);

	        homePage.hoverSkinCareAndClickCleansers();

	        Assert.assertTrue( homePage.areProductsDisplayed(),"Products not displayed after clicking CLEANSERS");

	        System.out.println("SKIN CARE → CLEANSERS test passed");
	  }
	 @Test(priority = 3)
	 public void scrollAndAddToCartTest() 
	 {

	     HomePage homePage = new HomePage(driver);

	     homePage.scrollAndAddToCart();

	     
	 }
	 @Test(priority=4)
	 public void homeCartIconTest()
	 {

		    HomePage home = new HomePage(driver);

		    home.clickCartIconFromHeader();
	 }	
	 @Test(priority = 5)
	 public void lastCartScreenshotTest() throws Exception {

	     HomePage home = new HomePage(driver);

	     Thread.sleep(2000); // wait till cart loads
	     home.takeLastCartScreenshot();
	 }
}
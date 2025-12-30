package Page_package;

import java.io.File;
import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class HomePage 
{


	WebDriver driver;
	  WebDriverWait wait;
	 
	  Actions actions;
	  @FindBy(xpath = "//a[contains(@href,'/productList/skin')]")
	    WebElement skinCareMenu;

	    // 🔹 Sub menu: CLEANSERS
	    @FindBy(xpath = "//a[normalize-space()='CLEANSERS']")
	    WebElement cleansersSubMenu;

	    // 🔹 Product grid (any product card on listing page)
	    @FindBy(xpath = "//div[contains(@class,'product')]")
	    WebElement productGrid;
	    
	    @FindBy(xpath = "//button[normalize-space()='Add to Cart']")
	    WebElement addToCartButton;
	    
	    @FindBy(xpath = "//a[contains(@href,'mycart')]")
	    WebElement cartIcon;
	   
	 
	  
	    // Price: High to Low option
	
	 public HomePage(WebDriver driver) 
	  {
	        this.driver = driver;
	        PageFactory.initElements(driver, this);
	        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	        actions = new Actions(driver);      
	  }
	 
	 public String getTitle() 
	  {
		return driver.getTitle();	
	  }
	 
	 public void hoverSkinCareAndClickCleansers()
	  {

	        wait.until(ExpectedConditions.visibilityOf(skinCareMenu));
	        actions.moveToElement(skinCareMenu).perform();

	        wait.until(ExpectedConditions.elementToBeClickable(cleansersSubMenu)).click();
	  } 
	 
	 public boolean areProductsDisplayed() 
	  {
	        return wait.until(ExpectedConditions.visibilityOf(productGrid)).isDisplayed();
	  }
	    
	   
	 public void scrollAndAddToCart() 
	 {

	        // Scroll to element
	        ((JavascriptExecutor) driver).executeScript(
	                "arguments[0].scrollIntoView({block:'center'});", addToCartButton);

	        // Wait until element is present
	        wait.until(ExpectedConditions.visibilityOf(addToCartButton));

	        // JS Click (avoids intercepted click issue)
	        ((JavascriptExecutor) driver).executeScript(
	                "arguments[0].click();", addToCartButton);
	 }
	 
	 public void clickCartIconFromHeader()
	 {

	        // Scroll to top (header area)
	        ((JavascriptExecutor) driver)
	                .executeScript("window.scrollTo(0, 0);");

	        // Wait until cart icon is clickable
	        wait.until(ExpectedConditions.elementToBeClickable(cartIcon));

	        // Use JavaScript click to avoid intercepted-click issues
	        ((JavascriptExecutor) driver)
	                .executeScript("arguments[0].click();", cartIcon);

	        System.out.println("Clicked Cart Icon from header");
	 }

	 public void takeLastCartScreenshot() throws IOException {
		  File src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);

		    FileHandler.copy( src,new File("./screenshots/Last_Cart_Page.png"));

		    System.out.println("Last Cart Page screenshot taken");
		}
	 }
	 	
		
	 


	

	

	

	
	
	
	

package Page_package;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class LoginPage 
{  

	 WebDriver driver;
	 WebDriverWait wait;

	    public LoginPage(WebDriver driver) 
	    {
	        this.driver = driver;
	        PageFactory.initElements(driver, this);
	        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	    }

		public void openLoginPage() 
		{
			// TODO Auto-generated method stub
			driver.get("https://www.womancart.in/login");
			wait.until(ExpectedConditions.visibilityOf(email));
		}
	  
	    @FindBy(xpath = "//input[@placeholder='Email']")
	    WebElement email;

	    @FindBy(xpath = "//input[contains(@placeholder,'password')]")
	    WebElement password;

	    @FindBy(xpath = "//button[@type='submit' and .//span[contains(text(),'Take me in')]]")
	    WebElement loginBtn;
	    
	    public void setValues(String Email, String Password) 
	    {
	        wait.until(ExpectedConditions.visibilityOf(email));
	        email.clear();
	        email.sendKeys(Email);

	        password.clear();
	        password.sendKeys(Password);

	        loginBtn.click();
	    }

	    
	    public boolean isLoginSuccess() 
	    {
	        return driver.getCurrentUrl().contains("my-account");
	    }
	    
}

package Base_package;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;

public class Base_class {
public static WebDriver driver;
	
	@BeforeTest
	public void setup() 
	{
		driver=new ChromeDriver();
		driver.manage().deleteAllCookies();
		driver.get("https://www.womancart.in/");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		
	}
	
	@AfterTest
	public void tearDown() {
		driver.quit();
	}

}

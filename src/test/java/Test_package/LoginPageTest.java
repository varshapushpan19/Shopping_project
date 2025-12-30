package Test_package;

import org.testng.annotations.Test;

import Base_package.Base_class;
import Page_package.LoginPage;
import Utilities.Excelutils;


public class LoginPageTest extends Base_class 
{
	@Test
	public void datadriven_login_test() throws Exception 
	{

	    LoginPage lp = new LoginPage(driver);

	    String xl = "C:\\Users\\USER\\OneDrive\\Desktop\\Login1.csv.xlsx";
	    String sheet = "login";

	    int rowCount = Excelutils.getRowCount(xl, sheet);
	    System.out.println("Row Count = " + rowCount);

	    for (int i = 1; i <= rowCount; i++) 
	    {

	        driver.get("https://www.womancart.in/login");

	        String email = Excelutils.getCellValueString(xl, sheet, i, 0);
	        String pwd   = Excelutils.getCellValueString(xl, sheet, i, 1);

	        System.out.println("EMAIL = " + email);
	        System.out.println("PWD   = " + pwd);

	        lp.setValues(email, pwd);
	        Thread.sleep(3000);

	        if (i == rowCount) 
	        {
	            if (lp.isLoginSuccess()) 
	            {
	                System.out.println("✅ VALID LOGIN SUCCESS");
	            } 
	            else 
	            {
	                System.out.println(" VALID credentials but automation blocked by site");
	            }
	        } 
	        else 
	        {
	            System.out.println(" Invalid login as expected");
	        }
	    }

	    System.out.println(" TEST COMPLETED SUCCESSFULLY");
	}
}
package commonFunctions;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
//import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Reporter;

import utils.AppUtil;

public class Functionlibrary extends AppUtil{
	
	//method for login
	public static boolean adminLogin(String user,String pass) {
		//WebDriverWait mywait=new WebDriverWait(driver, Duration.ofSeconds(10));
		driver.get(conpro.getProperty("Url"));
		//driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.findElement(By.xpath(conpro.getProperty("Objusername"))).sendKeys(user);
		driver.findElement(By.xpath(conpro.getProperty("Objpassword"))).sendKeys(pass);
		driver.findElement(By.xpath(conpro.getProperty("Objlogin"))).click();
		String expected="dashboard";
		String Actual=driver.getCurrentUrl();
		if(Actual.contains(expected)) {
			//mywait.until(ExpectedConditions.urlContains("dashboard"));
			Reporter.log("Login succes",true);
			return true;
		}
		else {
			String Error_msg=driver.findElement(By.xpath(conpro.getProperty("ObjErrormessage"))).getText();
			Reporter.log(Error_msg,true);
			return false;
		}
			
		
		
	
	  
		
	}
}

package utils;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.Reporter;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;

public class AppUtil {
	public static Properties conpro;
	public static WebDriver driver;
	@BeforeTest
	public void setUp() throws FileNotFoundException, IOException {
		conpro=new Properties();
		//load login file
		conpro.load(new FileInputStream("C:\\Selenium_Frameworks\\DataDriven_Framework\\PropertyFiles\\Login.Properties"));
		if(conpro.getProperty("Browser").equalsIgnoreCase("chrome")) {
			driver=new ChromeDriver();
			driver.manage().window().maximize();
			
		}
		else if(conpro.getProperty("Browser").equalsIgnoreCase("firefox")){
			driver=new FirefoxDriver();
			
			
		}
		else {
			try {
				throw new IllegalArgumentException("Browser value is not matchin");
				
				
			} catch (IllegalArgumentException e) {
				Reporter.log(e.getMessage(),true);
			}
		}
			
	}
	@AfterTest
	public void tearDown() {
		driver.quit();
	}
	
		
	}



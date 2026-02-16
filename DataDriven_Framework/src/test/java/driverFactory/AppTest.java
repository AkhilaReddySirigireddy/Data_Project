package driverFactory;

import org.testng.Reporter;
import org.testng.annotations.Test;

import com.relevantcodes.extentreports.ExtentReports;
import com.relevantcodes.extentreports.ExtentTest;
import com.relevantcodes.extentreports.LogStatus;

import commonFunctions.Functionlibrary;
import utils.AppUtil;
import utils.ExcelFileUtils;

public class AppTest  extends AppUtil {
	String inputpath="C:\\Selenium_Frameworks\\DataDriven_Framework\\DataTables\\TestData.xlsx";
	String outputpath="C:\\Selenium_Frameworks\\DataDriven_Framework\\DataTables\\DataDrivenResults.xls";
	ExtentReports reports;
	ExtentTest logger;
	@Test
	public void StartTest() throws Throwable {
		//define path to html report under target folder
		reports=new ExtentReports("C:\\Selenium_Frameworks\\DataDriven_Framework\\target");
		logger=reports.startTest("validate Login test");
		logger.assignAuthor("Akhila");
		
		//create reference object for excelfileutil class
		ExcelFileUtils xl=new ExcelFileUtils(inputpath);
		//count no.of rows in a sheet
		int rc=xl.rowCount("Logindata");
		Reporter.log("no.of.rows are " +rc,true);
		for(int i=1;i<=rc;i++) {
			//read username and password cellfrom excel
			String username=xl.getCellData("Logindata", i, 0);
			String password=xl.getCellData("Logindata", i,1);
			//print username and password in my console
			logger.log(LogStatus.INFO,username +"---------"+ password);
			//call login methods into functionallibrary class
			boolean res=Functionlibrary.adminLogin(username, password);
			if(res) {
				//if res true write paaa into status cell outputpath
				xl.setCellData("Logindata", i, 2, "pass", outputpath);
				logger.log(LogStatus.PASS,"valid username and password");
				
			}
			else {
				//if res true write paaa into status cell outputpath
				xl.setCellData("Logindata", i, 2, "fail", outputpath);
		         logger.log(LogStatus.FAIL,"Invalid username and password");
				
				
			}
			reports.endTest(logger);
			reports.flush();
			
		}
		
	}
	
	
	
	 

}

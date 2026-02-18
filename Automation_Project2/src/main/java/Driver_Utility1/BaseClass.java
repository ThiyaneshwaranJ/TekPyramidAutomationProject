package Driver_Utility1;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;

import com.beust.jcommander.Parameter;

import CSK.JSK.ObjectRepoUtility.LoginPage;
import DB_Utility.DataBaseUtility1;
import Utility_Files.ExcelUtility;
import Utility_Files.FileUtility;
import Utility_Files.FileUtility;



public class BaseClass {

	public DataBaseUtility1 db = new DataBaseUtility1();
	public FileUtility fu = new FileUtility();
	public ExcelUtility eu= new ExcelUtility();
	public WebDriverUtility wu = new WebDriverUtility();
	public WebDriver driver;
	public static WebDriver sdriver;
	
	
	@BeforeSuite 
	public void configBS() throws Exception {
		System.out.println("===CONNECT TO DB , REPORT CONFIG===");
		db.getdbConnection();
	}
	
	@BeforeClass 
	public void configBC () throws Exception{
		
		System.out.println("===LAUNCH BROWSER===");
		
		String Brow=fu.GetDataFromPropertyFile("browser");
		
		if(Brow.equals("chrome")) {
			driver=new ChromeDriver();
		}
		else if(Brow.equals("edge")){
			driver=new EdgeDriver();
		}
		else {
			driver=new ChromeDriver();
		}
		driver.manage().window().maximize();
	}
	
	
	@BeforeMethod
	public void configBM() throws Exception{
		String url1 =fu.GetDataFromPropertyFile("url");
		/*
		 * String user=fu.GetDataFromPropertyFile("mobileno"); String
		 * pass=fu.GetDataFromPropertyFile("pin");
		 */
		driver.get(url1);
		
		//LoginPage lp = new LoginPage(driver);
		//lp.LoginToWebsite(user, pass);
		
		
	}
	
	@AfterMethod
	public void configAM() {
		System.out.println("===LOGOUT===");
		LoginPage lp1=new LoginPage(driver);
		lp1.getSignoutbtn();
	}
	@AfterClass
	public void configAC() {
		System.out.println("===CLOSE THE BROWSER===");
		//driver.quit();
	}
	@AfterSuite
	public void configAS() throws Exception {
		db.closedbConnection();
	}
	
	
	
	
	
	
	
	

}

package Testcase1;

import static org.testng.Assert.assertEquals;

import java.time.Duration;

import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

import CSK.JSK.ObjectRepoUtility.HomePage;
import CSK.JSK.ObjectRepoUtility.NewsPage;
import CSK.JSK.ObjectRepoUtility.TeamsPage;
import Driver_Utility1.BaseClass;

public class SmokeTest1 extends BaseClass{
	
	@Test
	public void ClickTeamsTest() throws Exception {
		String name = eu.getDataFromExcel("data", 1, 0);
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		
		TeamsPage tp = new TeamsPage(driver);
		tp.getTeams().click();
		String check = tp.getName().getText(); 
		
		Assert.assertEquals(check,name,"Captain name is not matching");
	    
	    System.out.println("Captain name is matching");
	}
	
	@Test
	public void ClickVideoTest() throws InterruptedException {
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		HomePage hp = new HomePage(driver);
		hp.getVideo().click();
		hp.getPlayvideo().click();
		Thread.sleep(7000);
		hp.getPausevideo().click();
		driver.navigate().back();
		
		
	}
	@Test
	public void ClickNewsTest() {
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		NewsPage np= new NewsPage(driver);
		np.getNews().click();
		np.getHeadlines().click();
		String windowHandle = driver.getCurrentUrl();
		if(windowHandle.equals("https://www.joburgsuperkings.com/news-detail/512")) {
			System.out.println("Correct Page");
		}
		else {
			System.out.println("Wrong Page");
		}
	}
	

}

package Testcase3;

import java.awt.RenderingHints.Key;
import java.awt.Robot;
import java.awt.event.KeyEvent;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import CSK.JSK.ObjectRepoUtility.LinksPage;
import CSK.JSK.ObjectRepoUtility.MorePage;
import CSK.JSK.ObjectRepoUtility.SponsorsPage;
import Driver_Utility1.BaseClass;
public class SystemTest1 extends BaseClass{
	
	@Test
	public void ClickMoreTest() throws Exception {
		String wanders = eu.getDataFromExcel("data", 1, 3);
		MorePage mp = new MorePage(driver);
		mp.getMorebtn().click();
		String check = mp.getWandersbtn().getText();
		mp.getWandersbtn().click();
		Assert.assertEquals(check,wanders,"Wanderers Page Was Not Correct");
		System.out.println("Wanderers Page Was Correct");
		
		String terms1 = eu.getDataFromExcel("data", 2, 3);
		mp.getMorebtn().click();
		String check1 = mp.getTerms().getText();
	    mp.getTerms().click();
	    Assert.assertEquals(check1, terms1,"Terms and Conditions Page Was Not Correct");
	    System.out.println("Terms and Conditions Page Was Correct");
	    
	    String policy1 = eu.getDataFromExcel("data", 3, 3);
		mp.getMorebtn().click();
		String check2 = mp.getPolicy().getText();
		mp.getPolicy().click();
		Assert.assertEquals(check2, policy1,"Privacy Policy Page Was Not Correct");
	    System.out.println("Privacy Policy Page Was Correct");
	}
    @Test
    public void ClickSponsorsTest() throws Exception {
    	String dataFromExcel = eu.getDataFromExcel("data", 1, 4);
    	wu.waitForPageLoad(driver);
    	WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
    	SponsorsPage sp = new SponsorsPage(driver);
    	wu.moveToElement(driver, sp.getMahindra());
    	sp.getMahindra().click();
    	wu.switchNewBrowserTab(driver, "https://www.mahindra.com/#");
       driver.quit();
    }
    
    @Test
    public void ClickLinksTest() {
    	LinksPage lp = new LinksPage(driver);
    	wu.moveToElement(driver,lp.getFacebook());
    	lp.getFacebook().click();
    	wu.switchNewBrowserTab(driver, "https://www.facebook.com/JoburgSA20");
    	lp.getEmail().sendKeys("98945");
    	lp.getPass().sendKeys("12345");
    	wu.switchNewBrowserTab(driver,"https://www.joburgsuperkings.com/home");
    	lp.getInstagram().click();
    	wu.switchNewBrowserTab(driver, "https://www.instagram.com/accounts/login/?next=%2Fjoburgsuperkings%2F&source=omni_redirect");
    	driver.quit();
    }

}

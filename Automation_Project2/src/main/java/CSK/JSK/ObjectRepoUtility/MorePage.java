package CSK.JSK.ObjectRepoUtility;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class MorePage {
	
	WebDriver driver;
	public MorePage(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}

	@FindBy(xpath="//a[text()='More']")
	private WebElement morebtn;
	
	@FindBy(xpath="//button[text()='Wanderers']")
	private WebElement wandersbtn;
	
	@FindBy(xpath="//button[text()='Terms and Conditions']")
	private WebElement terms;
	
	@FindBy(xpath ="//button[text()='Privacy Policy']")
	private WebElement policy;
	
	
	public WebElement getMorebtn() {
		return morebtn;
	}

	public WebElement getWandersbtn() {
		return wandersbtn;
	}

	public WebElement getTerms() {
		return terms;
	}

	public WebElement getPolicy() {
		return policy;
	}
	

}

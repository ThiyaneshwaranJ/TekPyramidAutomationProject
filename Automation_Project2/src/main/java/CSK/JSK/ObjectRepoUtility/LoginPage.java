package CSK.JSK.ObjectRepoUtility;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage {
	WebDriver driver;
	public LoginPage(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	
	@FindBy(xpath="//a[contains(text(),' LOGIN ')]")
	private WebElement loginbtn;

	@FindBy(xpath="//input[@formcontrolname='mobile']")
	private WebElement mobileno;

	@FindBy(id="pin")
	private WebElement pin;
	
	@FindBy(xpath="//button[text()='Sign In']")
	private WebElement signinbtn;
	
	@FindBy(xpath="//a[contains(text(),' LOGOUT ')]")
	private WebElement signoutbtn;


	@FindBy(xpath="//a[text()='Gallery']")
	private WebElement gallery;
	
	@FindBy(xpath="//i[@aria-label='Next']//*[@enable-background='new 0 0 240.823 240.823']")
	private WebElement next;
	
	@FindBy(xpath="//div[contains(text(),'Match 10')]/following-sibling::div[contains(text(),'Catch all the action')]")
     private WebElement galphoto;	
	
	public WebElement getLoginbtn() {
		return loginbtn;
	}

	public WebElement getMobileno() {
		return mobileno;
	}

	public WebElement getPin() {
		return pin;
	}

	public WebElement getSigninbtn() {
		return signinbtn;
	}
	
	public WebElement getSignoutbtn() {
		return signoutbtn;
	}
	
	public WebElement getGallery() {
		return gallery;
	}
	public WebElement getNext() {
		return next;
	}

	public WebElement getGalphoto() {
		return galphoto;
	}
	
	public void LoginToWebsite(String user,String pass) {
		driver.manage().window().maximize();
		mobileno.sendKeys(user);
		pin.clear();
		pin.sendKeys(pass);
		signinbtn.click();
	}
	
	public void LogoutWebsite() {
		signoutbtn.click();
	}
	

}

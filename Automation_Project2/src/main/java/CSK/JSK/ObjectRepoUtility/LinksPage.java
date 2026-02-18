package CSK.JSK.ObjectRepoUtility;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LinksPage {
	WebDriver driver;
	public LinksPage(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	@FindBy(xpath="//div[@class='p-2']/descendant::i[@class='bi bi-instagram']")
	private WebElement instagram;
	
	@FindBy(xpath="//div[@class='p-2']/descendant::i[@class='bi bi-facebook']")
	private WebElement facebook;
	
	@FindBy(xpath="//input[@id='_r_1a_']")
	private WebElement email;
	
	@FindBy(xpath="//input[@id='_r_1e_']")
	private WebElement pass;

	public WebElement getInstagram() {
		return instagram;
	}

	public WebElement getFacebook() {
		return facebook;
	}
	
	public WebElement getEmail() {
		return email;
	}

	public WebElement getPass() {
		return pass;
	}
	
	

}

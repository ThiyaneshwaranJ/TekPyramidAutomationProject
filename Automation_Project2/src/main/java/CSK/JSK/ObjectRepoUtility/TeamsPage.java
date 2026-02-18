package CSK.JSK.ObjectRepoUtility;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class TeamsPage {
	WebDriver driver;
	public TeamsPage(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	@FindBy(xpath="//div[@id='navbarScroll']/descendant::a[text()='Team']")
	private WebElement teams;

	@FindBy(xpath="//span[text()='FAF DU']")
	private WebElement name;
	
	
	public WebElement getTeams() {
		return teams;
	}

	public WebElement getName() {
		return name;
	}

}

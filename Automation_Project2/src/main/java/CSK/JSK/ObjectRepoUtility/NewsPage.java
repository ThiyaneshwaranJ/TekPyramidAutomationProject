package CSK.JSK.ObjectRepoUtility;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class NewsPage {
	WebDriver driver;
	public NewsPage(WebDriver driver) {
        this.driver=driver;
        PageFactory.initElements(driver, this);
	}
	public WebElement getNews() {
		return news;
	}

	public WebElement getHeadlines() {
		return headlines;
	}
	@FindBy(xpath="//div[@id='navbarScroll']/descendant::a[text()='News']")
	private WebElement news;
	
	@FindBy(xpath="//div[contains(text(),'2026 T20 WC: Markram')]")
	private WebElement headlines;
	
	
	

}

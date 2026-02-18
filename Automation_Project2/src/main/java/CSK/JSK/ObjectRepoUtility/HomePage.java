package CSK.JSK.ObjectRepoUtility;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class HomePage {
	WebDriver driver;
	public HomePage(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}

	@FindBy(xpath="//a[text()='Videos']")
	private WebElement video;
	
	@FindBy(xpath="//div[contains(text(),' Make a Wish | Cricket')]")
	private WebElement playvideo;
	
	@FindBy(xpath="//video[@type='video/mp4']")
	private WebElement pausevideo;
	
	public WebElement getVideo() {
		return video;
	}

	public WebElement getPlayvideo() {
		return playvideo;
	}

	public WebElement getPausevideo() {
		return pausevideo;
	}
	
	
	

}

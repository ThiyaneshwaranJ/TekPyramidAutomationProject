package CSK.JSK.ObjectRepoUtility;


import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class FanZonePage {
	WebDriver driver;
	public FanZonePage(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(xpath="//a[text()='Fanzone']")
	private WebElement fanzone;

	@FindBy(xpath="//td[@class='number font']")
	private List<WebElement> allnumber;
	
	@FindBy(xpath="//td[@class='name font']")
	private List<WebElement> allnames;
	
	@FindBy(xpath="//td[@class='points font']")
	private List<WebElement> allpoints;
	
	public WebElement getFanzone() {
		return fanzone;
	}

	public List<WebElement> getAllnumber() {
		return allnumber;
	}

	public List<WebElement> getAllnames() {
		return allnames;
	}

	public List<WebElement> getAllpoints() {
		return allpoints;
	}
	

}

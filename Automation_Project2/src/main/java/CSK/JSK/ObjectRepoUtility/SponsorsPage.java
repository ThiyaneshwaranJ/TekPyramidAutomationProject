package CSK.JSK.ObjectRepoUtility;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class SponsorsPage {
	WebDriver driver;
	public SponsorsPage(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(xpath="//div[@class='web-view ng-star-inserted']/descendant::img[contains(@src,'Mahindra_20251229_114108.png')]")
	private WebElement mahindra;
	
	@FindBy(xpath="@FindBy(xpath=\"//div[@class='web-view ng-star-inserted']/descendant::img[contains(@src,'Mahindra_20251229_114108.png')]")
	private WebElement ola;
	
		public WebElement getMahindra() {
		return mahindra;
	}

		public WebElement getOla() {
			return ola;
		}
		
		


	
	

}

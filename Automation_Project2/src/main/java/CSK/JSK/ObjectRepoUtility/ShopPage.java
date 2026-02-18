package CSK.JSK.ObjectRepoUtility;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ShopPage {
	WebDriver driver;
	public ShopPage(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}

	@FindBy(xpath="//div[@id='navbarScroll']//a[text()='Shop']")
	private WebElement shop;
	
	@FindBy(xpath="//h2[contains(text(),'Featured products')]")
	private WebElement scroll;

	@FindBy(xpath="//a[@id='CardLink-template--18591888802025__featured_collection-9155197862121']")
	private WebElement product;
	
	@FindBy(xpath="//fieldset[@class='js product-form__input product-form__input--pill']/descendant::label[@for='template--18591888965865__main-1-3']")
	private WebElement size;
	
	@FindBy(name="plus")
	private WebElement quantity;

	@FindBy(name="add")
	private WebElement cart;
	
	@FindBy(xpath="//a[@id='cart-notification-button']")
	private WebElement viewcart;
	
	@FindBy(xpath="//a[contains(text(),'Holiday Oversized')]")
	private WebElement cartverify;
	
	public WebElement getShop() {
		return shop;
	}

	public WebElement getProduct() {
		return product;
	}

	public WebElement getSize() {
		return size;
	}
	public WebElement getScroll() {
		return scroll;
	}
	public WebElement getQuantity() {
		return quantity;
	}

	public WebElement getCart() {
		return cart;
	}

	public WebElement getViewcart() {
		return viewcart;
	}

	public WebElement getCartverify() {
		return cartverify;
	}
	

}

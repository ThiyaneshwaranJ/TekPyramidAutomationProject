package Driver_Utility1;

import java.time.Duration;
import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class WebDriverUtility {
	public void waitForPageLoad(WebDriver driver) {
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
	}
	public void waitForElementPresent(WebDriver driver,WebElement element) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
		wait.until(ExpectedConditions.visibilityOf(element));	
	}
	public void clickElement(WebDriver driver, WebElement element) {
	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
	    wait.until(ExpectedConditions.visibilityOf(element));
	    wait.until(ExpectedConditions.elementToBeClickable(element));
	    element.click();
	}
	
	public void switchNewBrowserTab(WebDriver driver , String partiallink){
	  Set<String> ids = driver.getWindowHandles();
	  Iterator<String> it = ids.iterator();
	  while(it.hasNext()) {
		  String windowid = it.next();
		  driver.switchTo().window(windowid);
		  String url = driver.getCurrentUrl();
		  if(url.contains(partiallink)) {
			  break;
		  }
	  }
	}
	  public void getTitleMatch(WebDriver driver , String partialtitle){
		  Set<String> ids = driver.getWindowHandles();
		  Iterator<String> it = ids.iterator();
		  while(it.hasNext()) {
			  String windowid = it.next();
			  driver.switchTo().window(windowid);
			  String url = driver.getTitle();
			  if(url.contains(partialtitle)) {
				  break;
			  }
		  }
	}
	  
	  public void switchToFrame(WebDriver driver, int index) {
		  driver.switchTo().frame(index);
	  }
	  public void switchToFrame(WebDriver driver, String nameid) {
		  driver.switchTo().frame(nameid);
	  }
	  public void switchToFrame(WebDriver driver, WebElement element) {
		  driver.switchTo().frame(element);
	  }
	  public void switchToAlertAndAccept(WebDriver driver) {
		  driver.switchTo().alert().accept();
	  }
	  public void switchToAlertAndCalcel(WebDriver driver) {
		  driver.switchTo().alert().dismiss();
	  }
	  public void select(WebElement element,String text) {
		  Select s = new Select(element);
		  s.selectByVisibleText(text);
	  }
	  public void select(WebElement element,int index) {
		  Select s1 = new Select(element);
		  s1.selectByIndex(index);
	  }
	  public void select1(WebElement element,String value) {
		  Select s = new Select(element);
		  s.selectByVisibleText(value);
	  }
	  public void moveToElement(WebDriver driver, WebElement element) {
		  Actions a = new Actions(driver);
		  a.moveToElement(element).perform();
	  }
	  public void DoubleClick(WebDriver driver, WebElement element) {
		  Actions a = new Actions(driver);
		  a.doubleClick(element);
	  }
	  public void ContextClick(WebDriver driver, WebElement element) {
		  Actions a = new Actions(driver);
		  a.contextClick(element);
	  }  public void DragAndDrop(WebDriver driver, WebElement element,WebElement element1) {
		  Actions a = new Actions(driver);
		  a.dragAndDrop(element, element1);
	  }  public void clickAndHold(WebDriver driver, WebElement element) {
		  Actions a = new Actions(driver);
		 a.clickAndHold(element);
	  }
	  
	  

}

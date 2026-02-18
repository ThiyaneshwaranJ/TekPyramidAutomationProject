package Testcase2;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.time.Duration;
import java.util.List;

import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.testng.annotations.Test;

import CSK.JSK.ObjectRepoUtility.FanZonePage;
import CSK.JSK.ObjectRepoUtility.LoginPage;
import CSK.JSK.ObjectRepoUtility.ShopPage;
import Driver_Utility1.BaseClass;

public class IntegrationTest1 extends BaseClass {

	@Test(groups="IT")
	public void CredendialsTest() throws Exception {
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		String mobno = eu.getDataFromExcel("data", 1, 1);
		String pin = eu.getDataFromExcel("data", 1, 2);
		LoginPage lp = new LoginPage(driver);
		lp.getLoginbtn().click();
		lp.LoginToWebsite(mobno, pin);

		Thread.sleep(5000);

		lp.getGallery().click();
		lp.getGalphoto().click();
		WebElement next = lp.getNext();
		for (int i = 0; i <= 5; i++) {
			next.click();
		}
		driver.navigate().back();
		lp.LogoutWebsite();
	}

	@Test(groups="IT")
	public void ClickShopTest() throws InterruptedException {
		wu.waitForPageLoad(driver);
		ShopPage sp = new ShopPage(driver);
		sp.getShop().click();
		wu.moveToElement(driver, sp.getScroll());
		String text = sp.getProduct().getText();
		sp.getProduct().click();
		sp.getSize().click();

		sp.getQuantity().click();
		sp.getCart().click();
		sp.getViewcart().click();
		String text1 = sp.getCartverify().getText();

		if (text.equals(text1)) {
			System.out.println("Both The Product Is Correct");
		} else {
			System.out.println("Both The Product Is Wrong");
		}
	}
	@Test(groups="IT")
	 public void ClickFanZoneTest() throws Exception { 
		FanZonePage fz = new FanZonePage(driver); 
		fz.getFanzone().click(); 
		List<WebElement> allnumber = fz.getAllnumber(); 
		List<WebElement> allnames = fz.getAllnames();
		List<WebElement> allpoints = fz.getAllpoints(); 
		FileInputStream fis = new
			  FileInputStream("./resource/JSKTeam.xlsx"); 
		Workbook wb = WorkbookFactory.create(fis); 
			  Sheet sheet = wb.createSheet("TeamsDatas7");
			  
			  // Header row 
			  Row header = sheet.createRow(0);
			  header.createCell(0).setCellValue("Serial No");
			  header.createCell(1).setCellValue("Name");
			  header.createCell(2).setCellValue("Points");
			  
			  // Write data
			  for (int i = 0; i < allnumber.size() && i < allnames.size() &&
			  i < allpoints.size(); i++) { Row row = sheet.createRow(i + 1);
			  row.createCell(0).setCellValue(allnumber.get(i).getText());
			  row.createCell(1).setCellValue(allnames.get(i).getText());
			  row.createCell(2).setCellValue(allpoints.get(i).getText()); }
			  
			  // Save Excel 
			  FileOutputStream fos = new
			  FileOutputStream("./resource/JSKTeam.xlsx"); wb.write(fos); wb.close();
			  fos.close();
			  
			  System.out.println("Excel file created successfully"); }

}

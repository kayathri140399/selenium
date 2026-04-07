package testcase;

import java.io.IOException;
import java.time.Duration;
import org.testng.asserts.*;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import base.BaseTest;
import Utils.ExcelUtils;
import Utils.ExtentReportManager;
import Utils.Log;
import pages.CheckoutPage;
import pages.HomePage;
import pages.HomePagePractice;

public class FirstTest extends BaseTest {
	
	@DataProvider(name="SearchData")
	public Object[][] getSearchData() throws IOException{
		
		String filePath = System.getProperty("user.dir")+"/testdata/testdata.xlsx";
		ExcelUtils.loadExcel(filePath, "Sheet1");
		int rowCount = ExcelUtils.getRowCount();
		Object[][] data = new Object[rowCount-1][1];
		
		for(int i=1; i<rowCount; i++) {
			
			data[i-1][0] = ExcelUtils.getCellData(i, 0);	// Username
			//data[i-1][1] = ExcelUtils.getCellData(i, 1);	// Password
		}
		ExcelUtils.closeExcel();
		return data;
	}
	
	//@SuppressWarnings({ "restriction", "restriction", "restriction", "restriction" })
	
	@Test(priority = 1)

	public void launchApplication() throws InterruptedException{
		test = ExtentReportManager.createTest("Login Test - ");

		test.info("Navigating to URL");
		 Log.info("Login info");
		
		
		HomePage homepage = new HomePage(driver);
		String title = homepage.gettitlemethod();
		System.out.println(title);
		//assert title.equals("GreenKart - veg and fruits kart" );
		SoftAssert soft = new SoftAssert();
		soft.assertEquals(title,"GreenKart - veg and fruits kart","titles not matching");
		soft.assertAll();
	}
	 @Test(priority = 2, dataProvider = "SearchData")
	    public void searchProduct(String Veg) throws InterruptedException {
		 Log.info("searching product");

	       HomePage homepage = new HomePage(driver);
	 
	       homepage.searchItem(Veg);
	       homepage.searchButton();
	       Thread.sleep(3000);
	       
	       homepage.ProductName(Veg+" - 1 Kg");
	       
	    }
	 @Test(priority = 3)
	    public void addToCart() {

	        HomePage homepage = new HomePage(driver);   

	      
	        homepage.addToCart();
	        homepage.cartIcon();
	 }
	 @Test(priority = 4)
	    public void placeOrder() {

	        HomePage homepage = new HomePage(driver);
	        homepage.proceedToCheckout();

	        CheckoutPage checkoutpage = new CheckoutPage(driver);  
	        checkoutpage.placeOrder();
	        checkoutpage.selectCountry("India");
	        checkoutpage.checkAgree();
	        checkoutpage.proceedButton();
	 }
	 

	 
		    
		

	
	
	
		
		
		
	 
	 
	 
	 
	 
	 
	    //Log.info("searching product");
		//Log.info("Add to cart");
		//Log.info("place order");
		
		
		
		//homepage.searchItem("carrot");
		//homepage.searchButton();
		//Thread.sleep(1000);
		//homepage.ProductName("Carrot - 1 Kg");
		//homepage.addToCart();
        //homepage.cartIcon();
        //String carttextobj = homepage.getTextverify();
		//soft.assertEquals(carttextobj, "Carrot - 1 Kg");
		//soft.assertAll();
		
        //homepage.proceedToCheckout();
        
        //CheckoutPage checkoutpage = new CheckoutPage(driver);
        //checkoutpage.placeOrder();
        //checkoutpage.selectCountry("India");
        //checkoutpage.checkAgree();
        //checkoutpage.proceedButton();
        
        
        
        
        
        
        
        
        
        
        //Click search button 
        //WebElement searchButton = driver.findElement(By.className("search-button"));
        //searchButton.click();
        
        //click add to cart
        //WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(15));
        //wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//h4[@class=\"product-name\"]")));
        //WebElement addtoCart = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[@type='button' and (contains(text(),'ADD TO CART'))]")));
        //addtoCart.click();
        
        //click cartIcon
        //WebElement cartIcon = driver.findElement(By.cssSelector("a.cart-icon"));
        //cartIcon.click();
        
        //click proceed to checkout
        //WebElement proceedToCheckout = driver.findElement(By.xpath("//button[contains(text(),'PROCEED TO CHECKOUT')]"));
        //proceedToCheckout.click();
        
        //click place order
        //WebDriverWait wait1 = new WebDriverWait(driver,Duration.ofSeconds(10));
        //WebElement placeOrder = wait1.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[contains(text(),'Place Order')]")));
        //placeOrder.click();
       
        //select the values from dropdown
        //WebDriverWait wait2 = new WebDriverWait(driver,Duration.ofSeconds(10));
        //WebElement select = wait2.until(ExpectedConditions.elementToBeClickable(By.xpath("//select")));
        //select.click();
        
        //Agree to terms and conditions
        //WebDriverWait wait3 = new WebDriverWait(driver,Duration.ofSeconds(10));
        //WebElement chkAgree = wait3.until(ExpectedConditions.elementToBeClickable(By.xpath("//input[@type=\'checkbox\']")));
        //chkAgree.click();
        
        //Proceed
        //WebElement proceed = driver.findElement(By.xpath("//button[contains(text(),\'Proceed\')]"));
        //proceed.click();
        
        //close browser 
        //driver.quit();  
	}


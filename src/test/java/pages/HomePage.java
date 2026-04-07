package pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class HomePage {
	private WebDriver driver;
	private By searchBox = By.xpath("//input[@type='search']");
	private By searchButton = By.className("search-button");
	private By ProductName = By.xpath("//h4[@class='product-name' and contains(text(),vegetable]");
	private By addToCart = By.xpath("//button[@type='button' and (contains(text(),'ADD TO CART'))]");
	private By cartIcon = By.cssSelector("a.cart-icon");
	private By proceedToCheckout = By.xpath("//button[contains(text(),'PROCEED TO CHECKOUT')]");
	private By carttextverify = By.xpath("//h4");
	
	public HomePage(WebDriver driver){
		this.driver=driver;
	}
	public String gettitlemethod() {
		return driver.getTitle().strip();
	}
	public String getTextverify() {
		return driver.findElement(carttextverify).getText();
	}
	public void searchItem(String vegetable) {
		driver.findElement(searchBox).clear();
		driver.findElement(searchBox).sendKeys(vegetable);	
	}
	public void searchButton() {
		driver.findElement(searchButton).click();		
	}
	public void ProductName(String vegetable) {
		WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(15));
		By product = By.xpath("//h4[@class='product-name' and contains(text(),'"+vegetable+"')]");
		wait.until(ExpectedConditions.elementToBeClickable(product));	
		driver.findElement(addToCart).click();
	}
	public void addToCart() {
		WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(10));
		wait.until (ExpectedConditions.elementToBeClickable(searchButton));
		//driver.findElement(addToCart).click();
	}
	public void cartIcon() {
		driver.findElement(cartIcon).click();
	}
	
	public void proceedToCheckout() {
		driver.findElement(proceedToCheckout).click();
	}
	
	

}

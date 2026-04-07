package pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class CheckoutPage {
	private WebDriver driver;
	private By placeOrder = By.xpath("//button[contains(text(),'Place Order')]");
	private By selectCountry = By.xpath("//select");
	private By checkAgree = By.xpath("//input[@type='checkbox']");
	private By proceedButton = By.xpath("//button[contains(text(),'Proceed')]");
	
	public CheckoutPage(WebDriver driver) {
		this.driver=driver;
		
	}
	public void placeOrder() {
		WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(10));
		wait.until(ExpectedConditions.elementToBeClickable(placeOrder));
		driver.findElement(placeOrder).click();
	}
	public void selectCountry(String country) {
		WebDriverWait wait1 = new WebDriverWait(driver,Duration.ofSeconds(10));
		wait1.until(ExpectedConditions.elementToBeClickable(selectCountry));
		driver.findElement(selectCountry).sendKeys(country);
	}
	public void checkAgree() {
		WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(10));
		wait.until(ExpectedConditions.elementToBeClickable(checkAgree));
		driver.findElement(checkAgree).click();
		
	}
	public void proceedButton() {
		driver.findElement(proceedButton).click();
	}

}

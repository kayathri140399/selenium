package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class Iframes {
	private WebDriver driver;
	private By iframe1 = By.xpath("//iframe[@id='iframeResult']");
	private By iframe2 = By.xpath("//iframe[@src='demo_iframe.htm']");
	
	public Iframes(WebDriver driver) {
		this.driver=driver;
	}
	public void switchIframe1() {
		WebElement outerframe = driver.findElement(iframe1);
		driver.switchTo().frame(outerframe);
		
	}
	public void switchIframe2() {
		WebElement innerframe = driver.findElement(iframe2);
		driver.switchTo().frame(innerframe);
		System.out.println(driver.findElement(By.xpath("//h1")).getText());
	}
	public void exitframe() {
		driver.switchTo().defaultContent();
	}
	
	
	
}

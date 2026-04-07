package pages;

import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;
import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.SearchContext;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class HomePagePractice {
	private WebDriver driver;
	private By nameField = By.xpath("//input[@id='name']");
	private By emailField = By.xpath("//input[@id='email']");
	private By phoneField = By.xpath("//input[@id='phone']");
	private By address = By.xpath("//textarea[@id='textarea']");
	private By genderButtonMale = By.xpath("//input[@id='male']");
	private By genderButtonFemale = By.xpath("//input[@id='female']");
	private By day1 = By.xpath("//input[@id='sunday']");
	private By day2 = By.xpath("//input[@id='monday']");
	private By day3 = By.xpath("//input[@id='tuesday']");
	private By day4 = By.xpath("//input[@id='wednesday']");
	private By day5 = By.xpath("//input[@id='thursday']");
	private By day6 = By.xpath("//input[@id='friday']");
	private By day7 = By.xpath("//input[@id='saturday']");
	private By country = By.xpath("//select[@id='country']");
	private By colors = By.xpath("//select[@id='colors']");
	private By animals = By.xpath("//select[@id='animals']");
	private By datepicker1 = By.xpath("//input[@id='datepicker']");
	private By datepicker2 = By.xpath("//input[@name='SelectedDate']");
	private By startdate = By.xpath("//input[@id='start-date']");
	private By enddate = By.xpath("//input[@id='end-date']");
	private By submitbutton = By.xpath("//button[@class='submit-btn']");
	private By Homelink = By.xpath("//a[@class='home-link']");
	private By commentsatom = By.xpath("//a[@class='feed-link']");
	private By choosefile = By.xpath("//input[@id='singleFileInput']");
	private By choosefiles = By.xpath("//input[@id='multipleFilesInput']");
	private By uploadsinglefile = By.xpath("//button[@type='submit' and contains(text(),'Upload Single File')]");
	private By uploadmultiplefile = By.xpath("//button[@type='submit' and contains(text(),'Upload Multiple Files')]");
	private By smartphone = By.xpath("//table[@id='productTable']//td [contains(text(),'Smartphone')]/parent::tr//input");
	private By laptop = By.xpath("//table[@id='productTable']//td [contains(text(),'Laptop')]/parent::tr//input");
	private By Tablet = By.xpath("//table[@id='productTable']//td [contains(text(),'Tablet ')]/parent::tr//input");
	private By smartwatch = By.xpath("//table[@id='productTable']//td [contains(text(),'Smartwatch ')]/parent::tr//input");
	private By wirelessearbuds = By.xpath("//table[@id='productTable']//td [contains(text(),'Wireless Earbuds')]/parent::tr//input");
	private By bluetoothspeaker = By.xpath("//table[@id='productTable']//td [contains(text(),'Bluetooth Speaker')]/parent::tr//input");
	private By tabs = By.xpath("//input[@class='wikipedia-search-input']");
	private By search = By.xpath("//input[@class='wikipedia-search-button']");
	private By Dynamicbuttonstart = By.xpath("//button[@name='start']");
	private By Dynamicbuttonstop = By.xpath("//button[@name='stop']");
	private By simplealert = By.xpath("//button[@id='alertBtn']");
	private By confirmationalert = By.xpath("//button[@id='confirmBtn']");
	private By promptalert = By.xpath("//button[@id='promptBtn']");
	private By newtab = By.xpath("//button[contains(text(),'New Tab')]");
	private By popupwindows = By.xpath("//button[@id='PopUp']");
	private By pointme = By.xpath("//button[@class='dropbtn']");
	private By mobiles = By.xpath("//a[@href=\"#\" and contains(text(),'Mobiles')]");
	private By laptops = By.xpath("//a[@href=\"#\" and contains(text(),'Laptops')]");
	private By doubleclick1 = By.xpath("//input[@value=\'Hello World!']");
	private By doubleclick2 = By.xpath("//input[@id='field2']");
	private By copytext = By.xpath("//button[@ondblclick='myFunction1()']");
	private By dropable = By.xpath("//div[@id='droppable']");
	private By slider = By.xpath("//input[@id='amount']");
	
	private By statictable = By.xpath("//table[@name='BookTable']");
	private By Rows = By.xpath("//table[@name=\"BookTable\"]//tr");
	private By Tablerow1 = By.xpath("//table[@name=\"BookTable\"]//tr[1]");
	private By Tablerow2 = By.xpath("//table[@name=\"BookTable\"]//tr[2]");
	private By Tablerow3 = By.xpath("//table[@name=\"BookTable\"]//tr[3]");
	private By Tablerow4 = By.xpath("//table[@name=\"BookTable\"]//tr[4]");
	private By Tablerow5 = By.xpath("//table[@name=\"BookTable\"]//tr[5]");
	private By Tablerow6 = By.xpath("//table[@name=\"BookTable\"]//tr[6]");
	private By Tablerow7 = By.xpath("//table[@name=\"BookTable\"]//tr[7]");
	private By learnselunium = By.xpath("//table[@name=\"BookTable\"]//tr[2]/td[1]");
	private By Amit = By.xpath("//table[@name=\"BookTable\"]//tr[2]/td[2]");
	private By learnjava = By.xpath("//table[@name=\"BookTable\"]//tr[3]/td[1]");
	private By Mukesh = By.xpath("//table[@name=\"BookTable\"]//tr[3]/td[2]");
	private By learnJS = By.xpath("//table[@name=\"BookTable\"]//tr[4]/td[1]");
	private By Animesh = By.xpath("//table[@name=\"BookTable\"]//tr[4]/td[2]");
	private By Masterinselenium = By.xpath("//table[@name=\"BookTable\"]//tr[5]/td[1]");
	private By authorMukesh = By.xpath("//table[@name=\"BookTable\"]//tr[5]/td[2]");
	private By Masterinjava = By.xpath("//table[@name=\"BookTable\"]//tr[6]/td[1]");
	private By Amod = By.xpath("//table[@name=\"BookTable\"]//tr[6]/td[2]");
	private By MasterinJS = By.xpath("//table[@name=\"BookTable\"]//tr[7]/td[1]");
	private By authorAmit = By.xpath("//table[@name=\"BookTable\"]//tr[7]/td[2]");
	private By Brokenlinks = By.xpath("//div[@id=\"broken-links\"]//a");
	private By Dynamictable =By.xpath("//table[@id='taskTable']");
	private By singlefileupload1 = By.xpath("//input[@type='file'][@id='singleFileInput']");
	private By shadowroot = By.xpath("//div[@id='shadow_host']");
	
	
	
	
	
	public HomePagePractice(WebDriver driver) {
		
		this.driver=driver;
		
	}
	
	public void Name() {
		driver.findElement(nameField).sendKeys("Kayathri");
	}
	public void email() {
		driver.findElement(emailField).sendKeys("gayu@gmail.com");
	}
	public void phone() {
		driver.findElement(phoneField).sendKeys("1234567890");
	}
	public void Address() {
		driver.findElement(address).sendKeys("5, Gandhi Nagar, Chennai");
	}
	public void Gender() {
		driver.findElement(genderButtonFemale).click();
	}
	public void Days() {
		driver.findElement(day2).click();
	}
	public void Country() {
		driver.findElement(country).sendKeys("Germany");
	}
	public void Colors() {
		driver.findElement(colors).sendKeys("Green");
	}
	public void Animals() {
		driver.findElement(animals).sendKeys("Lion");
	}
	public void DatePicker1() {
		driver.findElement(datepicker1).sendKeys("02/05/2026");
	}
	public void Datepicker2() {
		WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(25));
		wait.until(ExpectedConditions.elementToBeClickable(datepicker2));
		driver.findElement(datepicker2).sendKeys("06/07/2026");
	}
	public void Datepicker3() {
		driver.findElement(startdate).sendKeys("07/02/2026");
	}
	public void endingdate() {
		driver.findElement(enddate).sendKeys("10/02/2026");
	}
	public void submit() {
		driver.findElement(submitbutton).click();
	}
	
	public void simpleAlert() {
		driver.findElement(simplealert).click();
		//WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(10));
		//wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[@id='alertBtn']")));
		Alert alert = driver.switchTo().alert();
		alert.accept();//click ok
	}
	public void ConfirmationAlert() {
		driver.findElement(confirmationalert).click();
		Alert alert = driver.switchTo().alert();
		alert.accept();//dismiss
	}
	public void promptAlert() {
		driver.findElement(promptalert).click();
		Alert alert = driver.switchTo().alert();
		alert.sendKeys("Harry Potter");
		alert.accept();//dismiss
	}
	public void Pointme() {
		driver.findElement(pointme).click();
		WebElement element = driver.findElement(By.xpath("//button[@class='dropbtn']"));
		Actions actions = new Actions(driver);
		actions.moveToElement(element).perform();
	}
	public void dragmethod() {
		WebElement source = driver.findElement(By.id("draggable"));
		WebElement target = driver.findElement(By.id("droppable"));

		Actions actions = new Actions(driver);
		actions.dragAndDrop(source, target).perform();	
	}
	public void copytext() {
		WebElement element = driver.findElement(By.xpath("//button[text()='Copy Text']"));

		Actions actions = new Actions(driver);
		actions.doubleClick(element).perform();
		actions.contextClick(element).perform();
	}
	public void SliderRange() {
		WebElement sliders = driver.findElement(slider);

		Actions actions = new Actions(driver);
		//move slider 100px to the right
		actions.clickAndHold(sliders);
		actions.moveByOffset(100, 0);
		actions.release();
		actions.perform();
	}
	public void newTab() {
		String parentWindow = driver.getWindowHandle();
		driver.findElement(newtab).click();
		Set<String> allwindows = driver.getWindowHandles();
		for(String window : allwindows) {
			if(!window.equals(parentWindow)) {
				System.out.println(window);
				driver.switchTo().window(window);
				driver.close();
			}
			driver.switchTo().window(parentWindow);
		}
			
	}
	public String getAuthorByBookName(String inputBook) { 

        List<WebElement> rows = driver.findElements(By.xpath("//table[@name='BookTable']//tr"));
        String author = "";
        for(int i = 1; i <= rows.size(); i++) {
        	String bookName = driver.findElement(By.xpath("//table[@name='BookTable']//tr[2]/td[1]")).getText();
        	if(bookName.equalsIgnoreCase(inputBook)) {
        		author = driver.findElement(By.xpath("//table[@name='BookTable']//tr[2]/td[2]")).getText();
                break;
        	}
        }
        return author;
        
      }
	public String getMemoryByProcessName(String processName) {
		List<WebElement> rows = driver.findElements(By.xpath("//table[@id='taskTable']//tr"));
		List<WebElement> head = driver.findElements(By.xpath("//table[@id='taskTable']/thead/tr/th"));
		String network ="Memory (MB)";
		int colNumber=0;
		for(int i=1; i<head.size();i++) {
			String headname = head.get(i).getText();
			if(headname.equalsIgnoreCase(network)) {
				colNumber=i;
				
				
				
			}
		}
		System.out.println(rows.size());
		String memory = "";
		
		for (int i = 1; i < rows.size(); i++) {
			List<WebElement> cols = rows.get(i).findElements(By.xpath("//table[@id='taskTable']//tr[" + i + "]//td"));
			System.out.println(cols.size());
			String name = cols.get(1).getText();  
			System.out.println(name);
			if (name.equalsIgnoreCase(processName)) {
				memory = cols.get(colNumber).getText();  
				
	            break;
	        }
	    }
		return memory;
	}
	
	public void Brokenlinks() throws MalformedURLException, IOException {
	List<WebElement> Links = driver.findElements(By.xpath("//div[@id=\"broken-links\"]"));{
	for (WebElement Link : Links) {
		String url = Link.getAttribute("href");
		if(url == null|| url.isEmpty()) {
			System.out.println("url is empty");
			continue;
		}
		HttpURLConnection connection = (HttpURLConnection) new URL(url).openConnection();
		connection.setRequestMethod("HEAD");
        connection.connect();

        int responseCode = connection.getResponseCode();

        if (responseCode >= 400) {
            System.out.println(url + " ---> Broken ("
                    + responseCode + ")");
        } else {
            System.out.println(url + " ---> Valid ("
                    + responseCode + ")");
        }
    }
	}
	}
	
	public void fileupload() {
		driver.findElement(singlefileupload1).sendKeys("C:\\Users\\Kayathri Venkatesan\\Documents\\Tosca Interview Documents\\API Testing Tosca.docx");
	}
	public void shadow() {
		SearchContext root = driver.findElement(shadowroot).getShadowRoot();
	}
	
	
}
		
		
	

	
		



	
	
	
	
	
	
	
	
	



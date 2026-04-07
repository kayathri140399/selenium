package testcase;

import java.io.IOException;
import java.net.MalformedURLException;
import java.util.List;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import Utils.ExcelUtils;
import base.BaseTest;
import pages.HomePagePractice;

public class AutomationPractice extends BaseTest{
	
	
	@Test
	public void testHomePagePractice() throws MalformedURLException, IOException {
		HomePagePractice homepagepractice = new HomePagePractice(driver);
		homepagepractice.Name();
		homepagepractice.email();
		homepagepractice.phone();
		homepagepractice.Address();
		homepagepractice.Gender();
		homepagepractice.Days();
		homepagepractice.Country();
		homepagepractice.Colors();
		homepagepractice.Animals();
		homepagepractice.DatePicker1();
		homepagepractice.Datepicker2();
		homepagepractice.Datepicker3();
		homepagepractice.endingdate();
		homepagepractice.submit();
		homepagepractice.Pointme();
		homepagepractice.dragmethod();
		homepagepractice.copytext();
		homepagepractice.SliderRange();
		String authorname = homepagepractice.getAuthorByBookName("Learn Selenium");
		System.out.println("author: "+ authorname);
		String Memory = homepagepractice.getMemoryByProcessName("Chrome");
		System.out.println("chromeMemory: " + Memory);
		homepagepractice.Brokenlinks();
		homepagepractice.fileupload();
		
		
		
	    //homepagepractice.simpleAlert();
	    //homepagepractice.ConfirmationAlert();
	    //homepagepractice.promptAlert();
	    //homepagepractice.newTab();
	    
	    

	}

	

	

	

	
	
}

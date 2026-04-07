package testcase;

import org.testng.annotations.Test;

import base.BaseTest;
import pages.Iframes;

public class testIframes extends BaseTest {
	@Test
	public void testframes() {
		Iframes ifrm = new Iframes(driver);
		ifrm.switchIframe1();
		ifrm.switchIframe2();
		ifrm.exitframe();
	}

}

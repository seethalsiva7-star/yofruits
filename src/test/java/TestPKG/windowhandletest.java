package TestPKG;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.Test;

import BasePKG.ENVsetupWindow;
//import BasePKG.YOEnvsetup;
//import PagePKG.Yoproductpage;
import PagePKG.windowhandling;

public class windowhandletest extends ENVsetupWindow {
	WebDriver driver;
	@Test
	public void handleMultipleWindowsTest() throws InterruptedException {
		windowhandling productDetails = new windowhandling(driver);

        // This will open new tab, perform actions, close tab, and return
        productDetails.openProductInNewTab();
    }

}

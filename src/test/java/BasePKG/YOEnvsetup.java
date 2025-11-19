package BasePKG;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
//import org.openqa.selenium.chrome.ChromeDriver;
//import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.AfterMethod;
//import org.testng.annotations.AfterMethod;
//import org.openqa.selenium.chrome.ChromeDriver;
//import org.openqa.selenium.firefox.FirefoxDriver;
//import org.testng.annotations.AfterClass;
//import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;

public class YOEnvsetup {
	 public WebDriver driver;
	 @BeforeMethod
	 public void preconditions() {
		 driver=new EdgeDriver();
		 String url="https://yofruits.com/";
		 driver.get(url);
		 driver.manage().window().maximize();
		 driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
	 }
//	 @AfterMethod
//	 public void postcondition() {
//		 driver.close();
//	 }

}

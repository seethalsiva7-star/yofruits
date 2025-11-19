package BasePKG;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;

public class ENVsetupWindow {
	WebDriver driver;
	@BeforeClass
	public void setup() {
	 System.out.println("===== Launching Edge Browser =====");

     // Initialize EdgeDriver
     driver = new EdgeDriver();

     // Maximize window and set timeouts
     driver.manage().window().maximize();
     driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));

     // Open the application
     String url = "https://yofruits.com/";
     driver.get(url);

     System.out.println("===== Browser Launched Successfully =====");
     System.out.println("Opened URL: " + url);
 }

 @AfterClass
 public void tearDown() {
     System.out.println("===== Closing Browser =====");
     if (driver != null) {
         driver.quit();
     }
     System.out.println("===== Browser Closed =====");
 }
 public WebDriver getDriver() {
     return driver;
 }

}

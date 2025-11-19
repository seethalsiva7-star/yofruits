package PagePKG;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class windowhandling {
	WebDriver driver;
	
	

	    // Example element: Product link that opens in a new tab
	    @FindBy(xpath = "//a[contains(text(),'View Details')]")
	    WebElement viewDetailsLink;

//	    @FindBy(xpath = "//button[@id='addToCart']")
//	    WebElement addToCartButton;

	    public windowhandling(WebDriver driver) {
	        this.driver = driver;
	        PageFactory.initElements(driver, this);
	    }

	    // Method to open the product details page in a new tab and handle the window switch
	    public void openProductInNewTab() throws InterruptedException {
	    	 if (driver == null) {
	             throw new IllegalStateException("Driver not initialized in windowhandling class!");
	         }

	         // Find the first product link
	         WebElement firstProduct = driver.findElement(By.xpath("(//a[contains(@class,'product-image')])[1]"));
	         String productLink = firstProduct.getAttribute("href");
	         System.out.println("Opening product link: " + productLink);

	         // Open in new tab using JS
	         ((JavascriptExecutor) driver).executeScript("window.open('" + productLink + "', '_blank');");

	         // Get all window handles
	         List<String> tabs = new ArrayList<>(driver.getWindowHandles());
	         System.out.println("Number of open tabs: " + tabs.size());

	         // Switch to new tab
	         driver.switchTo().window(tabs.get(1));
	         System.out.println("Switched to new tab. Title: " + driver.getTitle());

	         Thread.sleep(2000);

	         // Close new tab and switch back
	         driver.close();
	         driver.switchTo().window(tabs.get(0));
	         System.out.println("Switched back to main tab.");
	    }}





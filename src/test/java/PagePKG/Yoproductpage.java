package PagePKG;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Yoproductpage {
	WebDriver driver;
	WebDriverWait wait;
	@FindBy(xpath="/html/body/div/section[2]/div/div/div[1]/div/div[1]/a")
	WebElement shopnow;
	
	@FindBy(xpath="//*[@id=\"shop_page_product_card\"]/div[3]/div/div[3]/div/div/button[1]")
	WebElement add;
	
	public Yoproductpage(WebDriver driver) {
		this.driver=driver;
		this.wait = new WebDriverWait(driver, Duration.ofSeconds(20));
		PageFactory.initElements( driver,this);
	}
	public void product() {
		wait.until(ExpectedConditions.visibilityOf(shopnow));
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", shopnow);
	}
	public void addproduct() {
		 wait.until(ExpectedConditions.visibilityOf(add));
	        wait.until(ExpectedConditions.elementToBeClickable(add));
	        add.click();

	        // Optional: wait for a success message or updated cart badge
	        try {
	            wait.until(ExpectedConditions.or(
	                ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[contains(text(),'added to your cart')]")),
	                ExpectedConditions.textToBePresentInElementLocated(By.xpath("//span[@id='cart-count']"), "1")
	            ));
	        } catch (TimeoutException e) {
	            System.out.println("Cart update not detected immediately — might need a refresh or longer wait.");
	        }
	}
//	public void refresh() {
//		driver.navigate().refresh();
//	}

}

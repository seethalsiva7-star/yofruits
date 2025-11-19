package PagePKG;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Yoaddtocart {
	WebDriver driver;
	WebDriverWait wait;
	@FindBy(xpath="//button[contains(@class,'cart') or contains(@aria-label,'Cart')]")
	WebElement addtocart;
	
	@FindBy(xpath="//button[contains(text(),'Proceed') or contains(text(),'Checkout')]")
	WebElement proceedtocart;
	
	@FindBy(xpath="/html/body/div/section[2]/section/div/div/div[2]/div/div[2]/div/a[2]/button")
	WebElement proceedtopay;
	
	public Yoaddtocart(WebDriver driver) {
		this.driver=driver;
		 this.wait = new WebDriverWait(driver, Duration.ofSeconds(20));
		PageFactory.initElements( driver,this);
	}
	public void Addtocarthandle() {
		wait.until(ExpectedConditions.elementToBeClickable(addtocart)).click();
        wait.until(ExpectedConditions.visibilityOf(proceedtocart)).click();
        
	}
	public void checkoutbtn() {
		wait.until(ExpectedConditions.elementToBeClickable(proceedtopay)).click();
	}
	
	
	
	

}

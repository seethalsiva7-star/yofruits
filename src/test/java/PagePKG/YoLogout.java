package PagePKG;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class YoLogout {
	WebDriver driver;
	@FindBy(xpath="/html/body/div/header/div[2]/div/div/div[5]/button[2]/div[2]/a")
	WebElement HomeLoginLink;
	
	@FindBy(id="loginEmail")
	WebElement Yoemail;
	
	@FindBy(id="loginPassword")
	WebElement Yopass;
	
	@FindBy(id="loginAccount")
	WebElement YoLoginbtn;
	
	@FindBy(xpath="/html/body/div/header/div[2]/div/div/div[5]/button[2]/i")
	WebElement profile;
	
	@FindBy(xpath="/html/body/div/header/div[2]/div/div/div[5]/div[2]/ul/li[2]/a")
	WebElement LogOut;
	
	public YoLogout(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements( driver,this);
	}
	public void homeloginLinkLG() {
		HomeLoginLink.click();
	}
	public void setvalues(String email,String pwd) throws InterruptedException{
		Thread.sleep(3000);
		Yoemail.sendKeys(email);
		Thread.sleep(3000);
		Yopass.sendKeys(pwd);
		
	}
	public void loginbtnLG() {
		YoLoginbtn.click();
	}
	public void navigateLG() {
		driver.navigate().back();
	}
	public void profileclick() {
		 WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

		    WebElement profile = wait.until(
		        ExpectedConditions.elementToBeClickable(By.xpath("/html/body/div/header/div[2]/div/div/div[5]/button[2]"))
		    );
		    ((JavascriptExecutor)driver).executeScript("arguments[0].click();", profile);
	}
	
	public void logoutLOGIN() {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

	    WebElement LogOut = wait.until(
	        ExpectedConditions.elementToBeClickable(By.xpath("your_logout_xpath"))
	    );

	    ((JavascriptExecutor)driver).executeScript("arguments[0].click();", LogOut);
	}

}

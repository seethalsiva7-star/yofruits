package PagePKG;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;


public class YoLogin {
	WebDriver driver;
    
	@FindBy(xpath="/html/body/div/header/div[2]/div/div/div[5]/button[2]/div[2]/a")
	WebElement HomeLoginLink;
	
	@FindBy(id="loginEmail")
	WebElement Yoemail;
	
	@FindBy(id="loginPassword")
	WebElement Yopass;
	
	@FindBy(id="loginAccount")
	WebElement YoLoginbtn;
	
	

	public YoLogin(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements( driver,this);
		
	}
	public void homeloginLink() {
		HomeLoginLink.click();
	}
	
	public void setvalues(String email,String pwd) throws InterruptedException{
		
		Thread.sleep(3000);
		Yoemail.sendKeys(email);
		
		Thread.sleep(3000);
		Yopass.sendKeys(pwd);
		
	}
	public void loginbtn() {
		YoLoginbtn.click();
	}
//	public void navigat() {
//		driver.navigate().back();
//	}
	
		
	
	

}

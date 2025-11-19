package PagePKG;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class businessRegister {
	WebDriver driver;
	 WebDriverWait wait;
	@FindBy(xpath="/html/body/div/header/div[2]/div/div/div[5]/button[2]/div[2]/a")
	WebElement HomeLoginLink;
	
	@FindBy(xpath="//*[@id='pil2']/a/h4")
	WebElement createaccount;
	
	@FindBy(name="loginType2")
	WebElement businesslogin;
	
	@FindBy(id="registerFirstName")
    WebElement registerfirstname;
	
	@FindBy(id="registerLastName")
	WebElement registerlastname;
	
	@FindBy(id="bday")
	WebElement dob;
	
	@FindBy(id="registerEmail")
	WebElement Regemail;
	
	@FindBy(id="phoneNumber")
	WebElement Regphone;
	
	@FindBy(id="registerPassword")
	WebElement Regpwd;
	
	@FindBy(id="registerConfirmPassword")
	WebElement RegconformPwd;
	
	@FindBy(id="createAccount")
	WebElement createaccountbtn;
	
	
	public  businessRegister(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements( driver,this);
		  wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	}
   public void loginhomelink() {
	HomeLoginLink.click();
   }
	
	public void createaccountlink() {
		wait.until(ExpectedConditions.elementToBeClickable(createaccount)).click();
		
       wait.until(ExpectedConditions.visibilityOf(registerfirstname));
	}
	public void businessregradiobtn() {
		wait.until(ExpectedConditions.elementToBeClickable(businesslogin)).click();
	}
	
	public void setvalues(String email,String pwd,String RegFN,String RegLN,String DOB,String Phn,String ComfPwd) {
		registerfirstname.sendKeys(RegFN);
		registerlastname.sendKeys(RegLN);
		dob.sendKeys(DOB);
		Regemail.sendKeys(email);
		Regphone.sendKeys(Phn);
		Regpwd.sendKeys(pwd);
		RegconformPwd.sendKeys(ComfPwd);
		
	}
	public void createbutton(){
		 try {
	            wait.until(ExpectedConditions.elementToBeClickable(createaccountbtn)).click();
	        } catch (Exception e) {
	            org.openqa.selenium.JavascriptExecutor js = (org.openqa.selenium.JavascriptExecutor) driver;
	            js.executeScript("arguments[0].click();", createaccountbtn);
	        }
		
	}

}

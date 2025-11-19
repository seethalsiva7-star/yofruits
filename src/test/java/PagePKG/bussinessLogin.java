package PagePKG;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class bussinessLogin {
	WebDriver driver;
	@FindBy(xpath="/html/body/div/header/div[2]/div/div/div[5]/button[2]/div[2]/a")
	WebElement HomeLoginLink;
	
	@FindBy(xpath="/html/body/div/section/div[1]/div/div[1]/div/label[1]")
	WebElement bussinesssloginbtn;
	
	@FindBy(id="loginEmail")
	WebElement emailbusiness;
	
	@FindBy(id="loginPassword")
	WebElement passwordbusiness;
	
	@FindBy(id="loginAccount")
	WebElement loginbtn;
	
	public bussinessLogin(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements( driver,this);
	}
	public void homeclick() {
		HomeLoginLink.click();
	}
	public void radiobtn() {
		//bussinesssloginbtn.click();
		boolean radio=bussinesssloginbtn.isSelected();
		 if(radio==false) {
			 bussinesssloginbtn.click();
		 }
	}
	public void setvalues(String email,String pwd) {
		emailbusiness.sendKeys(email);
		passwordbusiness.sendKeys(pwd);
		
	}
	public  void loginclick() {
		loginbtn.click();
		
	}
	
	
	
	

}

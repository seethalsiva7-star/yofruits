package PagePKG;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class YoForgetPwd {
	WebDriver driver;
	

	@FindBy(xpath="/html/body/div/header/div[2]/div/div/div[5]/button[2]/div[2]/a")
	WebElement HomeLoginLink;
	
	@FindBy(xpath="//*[@id='loginForm']/div[3]/div/a")
	WebElement Forgettpwd;
	
	@FindBy(id="forget_email")
	WebElement Forgtemail;
	
	@FindBy(id="forget_password")
	WebElement verifyemail;
	
	public YoForgetPwd(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements( driver,this);
		
	}
	public void FGhomeloginLink() {
		HomeLoginLink.click();
	}
	public void setvalues(String FGemail) {
		
		Forgtemail.sendKeys("seethal@gmail.com");
	}
	public void FGlink() {
		Forgettpwd.click();
	}
	public void FGverifyemail() {
		verifyemail.click();
	}

}

package PagePKG;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class loginDDT {
	
	    WebDriver driver;

	    @FindBy(xpath="/html/body/div/header/div[2]/div/div/div[5]/button[2]/div[2]/a")
	    WebElement HomeLoginLink;

	    @FindBy(id="loginEmail")
	    WebElement Yoemail;

	    @FindBy(id="loginPassword")
	    WebElement Yopass;

	    @FindBy(id="loginAccount")
	    WebElement YoLoginbtn;

	    // Preloader element (the one blocking clicks)
	    By preloader = By.xpath("//div[@class='preloader']");

	    public loginDDT(WebDriver driver) {
	        this.driver = driver;
	        PageFactory.initElements(driver, this);
	    }

	    // ✅ Waits for preloader to disappear, then clicks login link
	    public void homeloginLink() {
	        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

	        // Wait until preloader is gone
	        wait.until(ExpectedConditions.invisibilityOfElementLocated(preloader));

	        // Wait until login link is clickable
	        wait.until(ExpectedConditions.elementToBeClickable(HomeLoginLink));

	        HomeLoginLink.click();
	    }

	    // ✅ Uses waits instead of Thread.sleep()
	    public void setvalues(String email, String pwd) {
	        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

	        wait.until(ExpectedConditions.visibilityOf(Yoemail));
	        Yoemail.clear();
	        Yoemail.sendKeys(email);

	        wait.until(ExpectedConditions.visibilityOf(Yopass));
	        Yopass.clear();
	        Yopass.sendKeys(pwd);
	    }

	    public void loginbtn() {
	        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	        wait.until(ExpectedConditions.elementToBeClickable(YoLoginbtn));
	        YoLoginbtn.click();
	    }
	

}


package PagePKG;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class YOhomepageLink {
	WebDriver driver;
	
	@FindBy(xpath="/html/body/div/header/div[2]/div/div/div[4]/nav/div/ul/li[1]/a")
	WebElement YOHome;
	
	@FindBy(xpath="/html/body/div/header/div[2]/div/div/div[4]/nav/div/ul/li[2]/a")
	WebElement YOcategory;
	
	@FindBy(xpath="/html/body/div/header/div[2]/div/div/div[4]/nav/div/ul/li[3]/a")
	WebElement YOsubscription;
	
	@FindBy(xpath="/html/body/div/header/div[2]/div/div/div[4]/nav/div/ul/li[4]/a")
	WebElement YOcareer;
	
	@FindBy(xpath="/html/body/div/header/div[2]/div/div/div[4]/nav/div/ul/li[5]/a")
	WebElement YOBlog;
	
	public YOhomepageLink(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements( driver,this);
		
	}
	public void YOhomeclick() {
		YOHome.click();
	}
	public void YOcategoryClick() throws InterruptedException {
		Thread.sleep(3000);
		YOcategory.click();
	}
	public void YOsubscription() throws InterruptedException {
		YOsubscription.click();
		Thread.sleep(3000);
	}
	public void YOcareerclick() throws InterruptedException {
		YOcareer.click();
		Thread.sleep(3000);
	}
	public void YOblogclick() throws InterruptedException {
		YOBlog.click();
		Thread.sleep(3000);
	}
	
	public void navigate() {
		driver.navigate().back();
	}
	

}

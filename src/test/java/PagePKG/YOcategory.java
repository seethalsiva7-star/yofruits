package PagePKG;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.WebDriverWait;

public class YOcategory {
	WebDriver driver;
	
	@FindBy(xpath="/html/body/div/header/div[2]/div/div/div[4]/nav/div/ul/li[2]/a")
	WebElement categoryhandle;
	
	@FindBy(xpath="/html/body/div/header/div[2]/div/div/div[4]/nav/div/ul/li[2]/ul/li[4]/a")
	WebElement categorybeverages;
	
	public YOcategory(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements( driver,this);
	}
	public void categorydropdowm() {
		WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(10));
		categoryhandle.click();
		Actions act=new Actions(driver);
		act.moveToElement(categorybeverages).perform();
		categorybeverages.click();
	}

}

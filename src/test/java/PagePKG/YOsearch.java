package PagePKG;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class YOsearch {
	WebDriver driver;
	
	@FindBy(xpath = "/html/body/div/header/div[2]/div/div/div[5]/div[1]/button")
	WebElement Homesearchbtn;
	
	@FindBy(id = "search-input")
    WebElement searchfield;
	
	@FindBy(id="search_button")
	WebElement searchbtn;
	
	public YOsearch(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements( driver,this);
		
	}
	public void homesearch() {
		Homesearchbtn.click();
	}
	public void entersearchvalues(String values) {
		searchfield.clear();
		searchfield.sendKeys(values);
	}
	public void clicksearch() {
		searchbtn.click();
	}

}

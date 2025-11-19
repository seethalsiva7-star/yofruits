package TestPKG;

import org.testng.annotations.Test;

import BasePKG.YOEnvsetup;
import PagePKG.YOhomepageLink;

public class HomeLinkTest extends YOEnvsetup{
	@Test
	
	public void Homelink() throws InterruptedException {
		YOhomepageLink li=new YOhomepageLink(driver);
		li.YOhomeclick();
		li.YOcategoryClick();
		li.YOsubscription();
		li.YOcareerclick();
		li.YOblogclick();
		li.navigate();
	}

}

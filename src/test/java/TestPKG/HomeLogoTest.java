package TestPKG;

import org.testng.annotations.Test;

import BasePKG.YOEnvsetup;
import PagePKG.YOLogo;

public class HomeLogoTest extends YOEnvsetup{
	@Test
	public void YOhomelogocheck() {
		YOLogo yo=new YOLogo(driver);
		yo.homelogoclick();
		
	}

}

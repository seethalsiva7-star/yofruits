package TestPKG;

import org.testng.annotations.Test;

import BasePKG.YOEnvsetup;
import PagePKG.YOcategory;

public class Dropdowncategorytest extends YOEnvsetup{
	@Test
	public void dropdown() {
		YOcategory ob=new YOcategory(driver);
		ob.categorydropdowm();
	}

}

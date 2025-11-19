package TestPKG;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.Test;

import BasePKG.YOEnvsetup;
import PagePKG.YoRegister;
import PagePKG.businessRegister;

public class Businessregtest extends YOEnvsetup{
	
	@Test
	public void Regtestactivity() {
		businessRegister ob=new businessRegister(driver);
		ob.loginhomelink();
		ob.createaccountlink();
		ob.businessregradiobtn();
		ob.setvalues("seethal1234@gmail.com","12345667899","mallutty","mohan", "2-02-2004","7689065400","12345667899");
		ob.createbutton();
	}
	

}

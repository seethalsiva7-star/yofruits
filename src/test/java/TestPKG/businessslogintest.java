package TestPKG;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.Test;

import BasePKG.YOEnvsetup;
import PagePKG.bussinessLogin;

public class businessslogintest extends YOEnvsetup {
	@Test
	public void radiobtn() {
	bussinessLogin ob=new bussinessLogin(driver);
	ob.homeclick();
	ob.radiobtn();
	ob.setvalues("seethal1234@gmail.com", "12345667899");
	ob.loginclick();
	
	}
}

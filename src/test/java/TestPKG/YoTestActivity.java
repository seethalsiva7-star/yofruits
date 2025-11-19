package TestPKG;

import org.testng.annotations.Test;

import BasePKG.YOEnvsetup;
import PagePKG.YoLogin;

public class YoTestActivity extends YOEnvsetup{
	@Test
	public void YoLoginActivity() throws InterruptedException {
		YoLogin ob=new YoLogin(driver);
		ob.homeloginLink();
		ob.setvalues("seethal@gmail.com","123456");
		ob.loginbtn();
		
	} 

}

package TestPKG;

import org.testng.annotations.Test;

import BasePKG.YOEnvsetup;
import PagePKG.YoLogout;

public class LogoutTest extends YOEnvsetup {
	@Test
	public void LOgout() throws InterruptedException {
		YoLogout lg=new YoLogout(driver);
		lg.homeloginLinkLG();
		lg.setvalues("shallu12@gmail.com","12345");
		lg.loginbtnLG();
		lg.navigateLG();
		
		lg.profileclick();
		lg.logoutLOGIN();
	}

}

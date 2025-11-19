package TestPKG;

import org.testng.annotations.Test;

import BasePKG.YOEnvsetup;
import PagePKG.YoForgetPwd;

public class ForgetTest extends YOEnvsetup {
	@Test
	public void yoFGPassword() {
		YoForgetPwd ob=new YoForgetPwd(driver);
		ob.FGhomeloginLink();
		ob.FGlink();
		ob.setvalues("seethal123@gmail.com");
		ob.FGverifyemail();
	}
	

}

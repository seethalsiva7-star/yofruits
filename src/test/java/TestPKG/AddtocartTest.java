package TestPKG;

import org.testng.annotations.Test;

import BasePKG.YOEnvsetup;
import PagePKG.YoLogin;
import PagePKG.Yoaddtocart;
import PagePKG.Yoproductpage;

public class AddtocartTest extends YOEnvsetup{
	@Test
	public void YOaddtocart() throws InterruptedException {
		YoLogin lo=new YoLogin(driver);
		Yoproductpage po=new Yoproductpage(driver);
		Yoaddtocart ob=new Yoaddtocart(driver);
		lo.homeloginLink();
		lo.setvalues("shallu@gmail.com","1234");
		lo.loginbtn();

		
		po.product();
		po.addproduct();
		Thread.sleep(3000);
		
        ob.Addtocarthandle();
        Thread.sleep(2000);
        ob.checkoutbtn();
        
	}

}

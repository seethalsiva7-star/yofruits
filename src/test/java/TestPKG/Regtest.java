package TestPKG;

import org.testng.annotations.Test;

import BasePKG.YOEnvsetup;
//import BasePKG.YOEnvsetup;
//import BasePKG.YoRegENVsetup;
import PagePKG.YoRegister;

public class Regtest extends YOEnvsetup{
	@Test
	public void Regtestactivity() {
		YoRegister ob=new YoRegister(driver);
		ob.loginhomelink();
		ob.createaccountlink();
		ob.setvalues("seethal@gmail.com","123456","manu","mohan", "2-02-2004","7689065436","123456");
		ob.createbutton();
	}
	
	

}

package TestPKG;

import java.io.IOException;

import org.testng.annotations.Test;

import BasePKG.YOEnvsetup;
//import PagePKG.YoLogin;
import PagePKG.loginDDT;
import UtilitiesPKG.loginUtilities;
//import UtilityTestPkg.excelUtilities;

public class csvlogintest extends YOEnvsetup{
	@Test
	public void logintestdatadriven() throws InterruptedException, IOException {
		loginDDT lo=new loginDDT(driver);
		String x1="C:\\Users\\SEETHAL\\Desktop\\automation\\YOlogin.xlsx";
		String sheet="sheet1";
		int rowcount=loginUtilities.getrowcount(x1, sheet);
		
		for(int i=1;i<rowcount;i++) {
			String username=loginUtilities.getcellvalue(x1, sheet, i, 0);
			String pwd=loginUtilities.getcellvalue(x1, sheet, i, 1);
			System.out.println("passsword:"+pwd);
			
			lo.homeloginLink();
			lo.setvalues(username, pwd);
			lo.loginbtn();
			
			
			String expectedurl="www.yofruit.com";
			String actualurl=driver.getCurrentUrl();
			
			if(actualurl.equalsIgnoreCase(expectedurl)) {
				System.out.println("pass");
			}
			else {
				System.out.println("fail");
			}
			
		}
	}

}

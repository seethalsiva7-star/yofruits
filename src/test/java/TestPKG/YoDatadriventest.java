package TestPKG;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import UtilitiesPKG.YOdatadriventest;
import BasePKG.YOEnvsetup;
import PagePKG.YOsearch;

public class YoDatadriventest extends YOEnvsetup{
	@DataProvider(name="searchdata")
	public Object[][]getsearch(){
		String excelpath="C:\\Users\\SEETHAL\\Desktop\\automation\\YOfruits.xlsx";
		return YOdatadriventest.getData(excelpath,"sheet1");
	}
	@Test(dataProvider="searchdata")
	public void searchtest(String searchvalues) {
		YOsearch sp=new YOsearch(driver);
		sp.homesearch();
		sp.entersearchvalues(searchvalues);
		sp.clicksearch();
	}
	
	

}

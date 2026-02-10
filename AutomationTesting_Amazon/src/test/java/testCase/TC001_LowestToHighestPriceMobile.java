package testCase;

import java.io.File;
import java.io.IOException;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.testng.annotations.Test;

import com.google.common.io.Files;

import pageObjects.LowestToHighestPriceMobile;
import testBase.BaseClass;

public class TC001_LowestToHighestPriceMobile extends BaseClass {
	
	@Test
	public void lowestPriceMobile() {
		LowestToHighestPriceMobile lp=new LowestToHighestPriceMobile(driver);
		lp.launchSite();
		lp.searchMobile();
		lp.search();
		lp.sorting();
		
		
		TakesScreenshot ts=(TakesScreenshot) driver;
		File f=ts.getScreenshotAs(OutputType.FILE);
		try {
			Files.copy(f, new File("E:\\Amazon Screenshot\\lowToHighPrice.png"));
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	
	

}

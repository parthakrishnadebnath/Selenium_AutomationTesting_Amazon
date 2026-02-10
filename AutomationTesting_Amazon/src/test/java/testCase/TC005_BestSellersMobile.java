package testCase;

import java.io.File;
import java.io.IOException;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;

import com.google.common.io.Files;

import pageObjects.BestSellersMobile;
import testBase.BaseClass;

public class TC005_BestSellersMobile extends BaseClass {
	public void bestSellersMobile() {
		BestSellersMobile lp=new BestSellersMobile(driver);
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

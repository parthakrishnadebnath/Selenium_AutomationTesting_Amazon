package testCase;

import java.io.File;
import java.io.IOException;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.testng.annotations.Test;

import com.google.common.io.Files;


import pageObjects.PrimeVideo;
import testBase.BaseClass;

public class TC006_PrimeVideo extends BaseClass {
	
	@Test
 public void bestSeller() {
	PrimeVideo pv=new PrimeVideo(driver);
	 pv.allOptions();
	 pv.primeVdo();
	 
	 
	 TakesScreenshot ts=(TakesScreenshot) driver;
		File f=ts.getScreenshotAs(OutputType.FILE);
		try {
			Files.copy(f, new File("E:\\Amazon Screenshot\\Catagory1.png"));
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
 }
}

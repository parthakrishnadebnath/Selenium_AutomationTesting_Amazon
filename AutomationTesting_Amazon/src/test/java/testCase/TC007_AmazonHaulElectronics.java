package testCase;

import org.testng.annotations.Test;

import pageObjects.AmazonHaulElectronics;
import testBase.BaseClass;

public class TC007_AmazonHaulElectronics extends BaseClass {
	
   @Test
   public void amazonHaulElectronics() {
	   AmazonHaulElectronics ah=new AmazonHaulElectronics(driver);
	   ah.amazonHaul();
	   ah.electronics();
   }
}

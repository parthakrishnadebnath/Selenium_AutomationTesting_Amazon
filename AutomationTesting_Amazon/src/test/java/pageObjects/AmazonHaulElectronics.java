package pageObjects;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.WebDriverWait;

public class AmazonHaulElectronics {
	WebDriver driver;
	WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(5));
	@FindBy(xpath="//a[contains(@href,'/haul/store?ref_=nav_cs_hul_disb')]")
	private WebElement btnAmazonHaul;
	@FindBy(xpath="//span[normalize-space()='Electronics']")
	private WebElement btnElectronics;
	
	public AmazonHaulElectronics(WebDriver driver) {
		this.driver = driver;
	    PageFactory.initElements(driver, this); 
	}
	
	public void amazonHaul() {
		btnAmazonHaul.click();
	}
	
	public void electronics() {
		btnElectronics.click();
	}

}

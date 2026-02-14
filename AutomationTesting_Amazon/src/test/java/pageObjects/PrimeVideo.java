package pageObjects;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class PrimeVideo {
	
	WebDriver driver;
	WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(5));
	@FindBy(xpath="//a[@id='nav-hamburger-menu']/span[text()='All']")
	private WebElement btnAllOption;
	@FindBy(xpath="//div[@class='hmenu hmenu-visible']//section[1]//ul[1]//li[1]//a[1]")
	private WebElement primeVideo;
	@FindBy(xpath="//a[normalize-space()='All Videos']")
	private WebElement allVideos;
	
	public PrimeVideo(WebDriver driver) {
		this.driver = driver;
	    PageFactory.initElements(driver, this); 
	}

	public void allOptions() {
		btnAllOption.click();
	}
	
	public void primeVdo() {
		primeVideo.click();
		
		
		wait.until(ExpectedConditions.visibilityOf(allVideos));
		allVideos.click();
	}
}

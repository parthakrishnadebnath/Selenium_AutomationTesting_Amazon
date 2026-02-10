package pageObjects;

import java.io.File;
import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.google.common.io.Files;

public class LowestToHighestPriceMobile {
	WebDriver driver;
	WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(5));
	@FindBy(xpath="//input[@id='twotabsearchtextbox']")
	private WebElement searchBox;
	@FindBy(xpath="//input[@id='nav-search-submit-button']")
	private WebElement searchBtn;
	@FindBy(xpath="//span[@class='a-dropdown-prompt']")
	private WebElement dropDownBtn;
	@FindBy(xpath="//span[@class='a-dropdown-prompt']")
	private WebElement dropDown;
	@FindBy(xpath="//a[text()='Price: Low to High']")
	private WebElement lowToHigh;
	
	@FindBy(xpath="//div[@cel_widget_id='MAIN-SEARCH_RESULTS-3']")
	private WebElement lowestPricePhone;
	
	
	
	public LowestToHighestPriceMobile(WebDriver driver) {
		this.driver = driver;
	    PageFactory.initElements(driver, this); 
	}

	public void launchSite() {
		driver.get("https://www.amazon.com/");
	}
	
	public void searchMobile() {
		searchBox.sendKeys("mobile phone");
		
	}
	public void search() {
		searchBtn.click();
		
	}
	
	
	
	public void sorting() {
		dropDownBtn.click();
		lowToHigh.click();
		wait.until(ExpectedConditions.visibilityOf(lowestPricePhone));
	}		
		
	
	
	

}

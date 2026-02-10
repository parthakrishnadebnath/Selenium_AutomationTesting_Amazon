package pageObjects;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class HighestToLowestPriceMobile {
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
	@FindBy(xpath="//a[text()='Price: High to Low']")
	private WebElement HighToLow;
	
	@FindBy(xpath="//div[@cel_widget_id='MAIN-SEARCH_RESULTS-3']")
	private WebElement lowestPricePhone;
	
	
	
	public HighestToLowestPriceMobile(WebDriver driver) {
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
		HighToLow.click();
		wait.until(ExpectedConditions.visibilityOf(lowestPricePhone));
	}		
		
	
	
	


}

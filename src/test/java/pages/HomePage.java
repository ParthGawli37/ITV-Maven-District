package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;

import base.BaseClass;
import utils.LoggerUtils;

public class HomePage extends BaseClass{
	
	WebDriver driver;
	
	//page specific locators
	
	@FindBy(css = "header button")
	WebElement btnLocation;
	
	@FindBy(css = "[role='dialog'] input[placeholder*='Search city']")
	WebElement edtCity;
	
	@FindBy(css = "[aria-label='Open search']")
	WebElement btnSearch;
	
	public HomePage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	//page specific methods
	
	public void selectCity(String city) {
		elementClick(btnLocation);
		enterText(edtCity, city);
		elementClick(driver.findElement(By.xpath("//*[@role='dialog']//button[.//span[normalize-space()='" + city + "']]")));
		waitFor(ExpectedConditions.textToBePresentInElement(btnLocation, city));
		LoggerUtils.info("Selected the city " + city);
	}
	
	public void clickSearch() {
		elementClick(btnSearch);
		LoggerUtils.info("Clicked on Search icon");
	}
	
}

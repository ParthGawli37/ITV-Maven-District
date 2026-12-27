package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;

import base.BaseClass;
import utils.LoggerUtils;

public class SearchPage extends BaseClass{
	
	WebDriver driver;
	
	//page specific WebElement locators
	
	@FindBy(css = "button[aria-haspopup='listbox']")
	WebElement btnFilter;
	
	@FindBy(xpath = "//*[@aria-label='Select tab']//*[@role='option'][contains(normalize-space(),'Movies')]")
	WebElement optMovies;
	
	@FindBy(css = "input[placeholder*='Search for events']")
	WebElement edtSearch;
	
	@FindBy(css = "#search-results-panel a[title][href*='/movies/']")
	WebElement lnkFirstMovie;
	
	@FindBy(css = "#search-results-panel a[data-search-nav-item] h5")
	WebElement lnkSearchResult;
	
	public SearchPage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	//page specific methods
	
	public void clickMovies() {
		elementClick(btnFilter);
		elementClick(optMovies);
		waitFor(ExpectedConditions.textToBePresentInElement(btnFilter, "Movies"));
		LoggerUtils.info("Clicked on Movies filter");
	}
	
	public String getFirstMovie() {
		String title = lnkFirstMovie.getDomAttribute("title").trim();
		LoggerUtils.info("First movie on the list is " + title);
		return title;
	}
	
	public void enterTextToSearch(String text) {
		enterText(edtSearch,text);
		LoggerUtils.info("Entered " + text + " in the search editbox");
	}
	
	public String getSearchResult() {
		String text = lnkSearchResult.getText().trim();
		LoggerUtils.info("Extracted Search Result text as " + text);
		return text;
	}
	
}

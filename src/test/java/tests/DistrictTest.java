package tests;

import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import base.BaseClass;
import pages.HomePage;
import pages.SearchPage;
import utils.ConfigReader;
import utils.LoggerUtils;

public class DistrictTest extends BaseClass{
	
	private static HomePage home;
	private static SearchPage search;
	
	@BeforeMethod(alwaysRun = true)
	public static void initializePages() {
		home = new HomePage(driver);
		search = new SearchPage(driver);
	}
	
	@Test
	public static void searchMovie() {
		
		home.selectCity(ConfigReader.get("city"));
		home.clickSearch();//click on the Search image on the Home page
		search.clickMovies();//show only movies on the Search page
		
		//Search for a movie that is showing now, so the test does not depend on one title
		String movie = search.getFirstMovie();
		search.enterTextToSearch(movie);
		
		Assert.assertEquals(search.getSearchResult().toLowerCase(), movie.toLowerCase());
		LoggerUtils.pass("Search Result is showing the correct Movie details");
		
	}
	
}

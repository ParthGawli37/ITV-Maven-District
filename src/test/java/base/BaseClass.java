package base;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import utils.ConfigReader;
import utils.DemoSite;
import utils.LoggerUtils;


public class BaseClass {
	protected static WebDriver driver;
	
	@BeforeMethod(alwaysRun = true)
	public static void setup() {

		String browser = ConfigReader.get("browser").toLowerCase();
		boolean headless = Boolean.parseBoolean(ConfigReader.get("headless"));
		
		switch (browser) {
		case "chrome":
			ChromeOptions chrome = new ChromeOptions();
			if(headless) {
				chrome.addArguments("--headless=new", "--window-size=1920,1080");
			}
			driver = new ChromeDriver(chrome);
			break;
			
		case "firefox":
			FirefoxOptions firefox = new FirefoxOptions();
			if(headless) {
				firefox.addArguments("-headless");
			}
			driver = new FirefoxDriver(firefox);
			break;
			
		case "edge":
			EdgeOptions edge = new EdgeOptions();
			if(headless) {
				edge.addArguments("--headless=new", "--window-size=1920,1080");
			}
			driver = new EdgeDriver(edge);
			break;
			
		default:
			throw new IllegalArgumentException("Unknown browser: " + browser + ". Use chrome, firefox or edge.");
		}
		
		if(!headless) {
			driver.manage().window().maximize();
		}
		
		boolean live = "live".equalsIgnoreCase(ConfigReader.get("site"));
		driver.get(live ? ConfigReader.get("url") : DemoSite.url());
		LoggerUtils.info("Launched the application");
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(timeout()));
	}
	
	@AfterMethod(alwaysRun = true)
	public static void tearDown() {
		if(driver == null) {
			return;
		}
		driver.quit();
		driver = null;
		LoggerUtils.info("Closed the browser");
	}
	
	private static int timeout() {
		return Integer.parseInt(ConfigReader.get("timeout"));
	}
	
	public static <T> T waitFor(ExpectedCondition<T> condition) {
		return new WebDriverWait(driver, Duration.ofSeconds(timeout())).until(condition);
	}
	
	public static void elementClick(WebElement elm) {
		waitFor(ExpectedConditions.elementToBeClickable(elm)).click();
	}
	
	public static void enterText(WebElement elm, String text) {
		waitFor(ExpectedConditions.elementToBeClickable(elm)).sendKeys(text);
	}
	
}

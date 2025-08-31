package pages;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import base.DriverSetup;
import utils.WaitUtils;

public class MoviePage {
	WebDriver driver;
	public String movieName;
	
	
	public MoviePage() {
		this.driver = DriverSetup.getDriver();
	}
	
	private By currRunning = By.xpath("/html/body/div[1]/div/div[2]/div[3]/div[1]/div[2]/div/div/div/div[2]/div/div[1]/div[1]/a/div/div[3]/div[1]/div");
	private By movieHead = By.cssSelector("h1");
	private By moviesTab = By.linkText("Movies");
	private List<By> uiElements = List.of(
		    By.linkText("Movies"),
		    By.linkText("Stream"),
		    By.xpath("//span[contains(text(),'Search for Movies, Events, Plays')]"),
		    By.linkText("Events"),
		    By.linkText("Plays"),
		    By.linkText("Sports"),
		    By.linkText("Activities"),
		    By.linkText("ListYourShow"),
		    By.linkText("Corporates"),
		    By.linkText("Offers"),
		    By.linkText("Gift Cards")
		);
	private By comingSoon = By.xpath("//img[@alt= 'Coming Soon']");
	private By cinemasLink = By.xpath("//img[@alt= 'Now Showing']");
	
	public void movieSearch() {
		movieName = driver.findElement(currRunning).getText();
		driver.findElement(currRunning).click();	
	}
	
	public boolean isMovieResult() {
		String res = driver.findElement(movieHead).getText();
		return movieName.equalsIgnoreCase(res);
	}
	
	public boolean isUIvisible() {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	    try {
	        for (By locator : uiElements) {
	            WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
	            if (!element.isDisplayed()) {
	                return false;
	            }
	        }
	        return true;
	    } catch (TimeoutException e) {
	        return false;
	    }
	}
	public void moviesTab() {
		driver.findElement(moviesTab).click();
	}
	public void exploreUpcomingMovies() {
		driver.findElement(comingSoon).click();
	}
	public boolean isLinkVisible() {
		WebElement link = WaitUtils.waitForElement(driver.findElement(cinemasLink), 10);
		return link.isDisplayed();
	}
	
	
}

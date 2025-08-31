package pages;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import base.DriverSetup;
import utils.WaitUtils;

public class CitySearchPage {
	WebDriver driver;
	String cityNameFromIcon;
	
	public CitySearchPage() {
		this.driver = DriverSetup.getDriver();
	}
	
	private By searchBox = By.id("dummy");
	private By cityNameHeader = By.cssSelector("div[id=\"common-header-region\"] > span");
	private By errMsg = By.xpath("//div[contains(text(),'No results found')]");
	private By cityIcon = By.cssSelector("ul > li:nth-child(1)");
	private By cityDropdown = By.xpath("//p[contains(text(),'View All Cities')]");
	

	public void search(String city) {
		driver.findElement(searchBox).sendKeys(city);
		Actions act = new Actions(driver);
		act.sendKeys(Keys.ENTER).perform();
		
	}
	public boolean cityMatch(String city) {
		return driver.findElement(cityNameHeader).getText().equalsIgnoreCase(city);
	}
	public boolean isErrMsg() {
		WebElement err = WaitUtils.waitForElement(driver.findElement(errMsg), 10);
		return err.isDisplayed();
	}
	public void selectIcon() {
		cityNameFromIcon = driver.findElement(cityIcon).getText();
		driver.findElement(cityIcon).click();
	}
	
	public boolean iconCityMatch() {
	    WebElement header = WaitUtils.waitForElement(driver.findElement(cityNameHeader), 10);
	    return header.getText().equalsIgnoreCase(cityNameFromIcon);
	}

	public void dropdown() {
		driver.findElement(cityDropdown).click();
	}
	public boolean isCityList() {
	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	    
	    WebElement othercities = WaitUtils.waitForElement(driver.findElement(By.xpath("//*[contains(text(),'Other Cities')]")), 10);	    
	    WebElement hideAllCities = WaitUtils.waitForElement(driver.findElement(By.xpath("//*[contains(text(), 'Hide all cities')]")), 10);
	    List<WebElement> cityList = wait.until(
	    	ExpectedConditions.refreshed(
	    		ExpectedConditions.visibilityOfAllElementsLocatedBy(
	    			By.xpath("//*[@id=\"bottomSheet-model-close\"]/div/div/div[2]/div[3]/ul/li")
	    		)
	        )
	    );
	    return othercities.isDisplayed() &&
	           hideAllCities.isDisplayed() &&
	           !cityList.isEmpty();
	}
}

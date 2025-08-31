package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import base.DriverSetup;
import utils.WaitUtils;

public class LoginPage {
	private WebDriver driver;
	
	public LoginPage() {
		this.driver = DriverSetup.getDriver();
	}

	private By popup = By.xpath("//p[text()='Delhi-NCR']");
	private By signinBtn = By.xpath("//div[text()='Sign in']");
	private By mob = By.cssSelector("input#userMobileNumber");
	private By contBtn = By.xpath("//div[text()='Continue']");
	private By otpPage = By.xpath("//div[text()='Verify your Mobile Number']");
	private By invalidNum = By.xpath("//div[text()='Invalid mobile number']");

	public void removePopup() {
		driver.findElement(popup).click();
	}
	public void signinBtn() {
		driver.findElement(signinBtn).click();
	}
	
	public void enterMobileNumber(String number) {
		driver.findElement(mob).sendKeys(number);
	}
	public void clickContinue() {
		driver.findElement(contBtn).click();
	}
	
	public boolean isOTPdisplayed() {
		return driver.findElement(otpPage).isDisplayed();
	}
	public boolean isErrMsgDisplayed() {
		return driver.findElement(invalidNum).isDisplayed();
	}
	public boolean ui() {
		WebElement mobileField = WaitUtils.waitForElement(driver.findElement(mob), 10);
		WebElement getStartedText = WaitUtils.waitForElement(driver.findElement(By.xpath("//*[contains(text(),'Get Started')]")), 10);
		WebElement googleButton = WaitUtils.waitForElement(driver.findElement(By.xpath("//*[contains(text(),'Continue with Google')]")), 10);

	    return mobileField.isDisplayed() && getStartedText.isDisplayed() && googleButton.isDisplayed();
	}

}

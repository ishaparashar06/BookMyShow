package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import base.DriverSetup;
import utils.WaitUtils;

public class GiftCardPage {
	WebDriver driver;
	
	public GiftCardPage() {
		this.driver = DriverSetup.getDriver();
	}
	
	private By giftCardTab = By.linkText("Gift Cards");
	private By balanceLink = By.xpath("//*[contains(text(),'Check Gift Card Balance')]");
	private By giftVoucherCode = By.id("gift-voucher");
	private By checkBtn = By.xpath("//*[contains(text(), 'Check Balance')]");
	private By errMsg = By.xpath("//p[contains(text(), 'Invalid Gift voucher Code')]");
	
	public void giftCardTab() {
		driver.findElement(giftCardTab).click();
	}
	public boolean isBalanceLinkVisible() {
		WebElement link = WaitUtils.waitForElement(driver.findElement(balanceLink), 10);
		return link.isDisplayed();
	}
	public void balanceLink() {
		driver.findElement(balanceLink).click();
	}
	public void enterCode(String code) {
		driver.findElement(giftVoucherCode).sendKeys(code);
		driver.findElement(checkBtn).click();
	}
	public boolean isErrMsg() {
		WebElement err = WaitUtils.waitForElement(driver.findElement(errMsg), 10);
		return err.isDisplayed();
	}
	
	
}

package stepDefinitions;

import org.openqa.selenium.WebDriver;
import org.testng.Assert;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.LoginPage;

public class LoginSteps {
	WebDriver driver;
	
	LoginPage loginPage = new LoginPage();
	
	@Given("user opens BookMyShow website")
	public void user_opens_book_my_show_website() {
//	    WebDriverManager.chromedriver().setup();
//	    driver = new ChromeDriver();
//	    driver.manage().window().maximize();
//	    driver.get("https://in.bookmyshow.com/");
	    loginPage.removePopup();
	}


	@When("user clicks on sign in button")
	public void user_clicks_on_sign_in_button() {
	    loginPage.signinBtn();
	}

	@When("enters valid mobile number")
	public void enters_valid_mobile_number() {
	    loginPage.enterMobileNumber("9999999999");
	    loginPage.clickContinue();
	}

	@Then("user should be directed to the OTP verification page")
	public void user_should_be_directed_to_the_otp_verification_page() {
		Assert.assertTrue(loginPage.isOTPdisplayed(), "OTP not sent to number");
	    
	}

	@When("enters invalid mobile number")
	public void enters_invalid_mobile_number() {
	    loginPage.enterMobileNumber("23232");
	}

	@Then("error message should be displayed")
	public void error_message_should_be_displayed() {
		Assert.assertTrue(loginPage.isErrMsgDisplayed(), "Error message not displayed");
	}

	@Then("login UI elements should be visible")
	public void login_ui_elements_should_be_visible() {
		Assert.assertTrue(loginPage.ui(), "Login UI elements not visible");
	}
}

package stepDefinitions;

import org.testng.Assert;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.GiftCardPage;

public class GiftCardSteps {
	
	GiftCardPage gfp = new GiftCardPage();
	@When("user navigates to Gift Cards section")
	public void user_navigates_to_gift_cards_section() {
	   gfp.giftCardTab();
	}

	@Then("check gift card balance link should be visible")
	public void check_gift_card_balance_link_should_be_visible() {
		Assert.assertTrue(gfp.isBalanceLinkVisible(), "Check Gift Card Balance link not visible");
	}

	@When("clicks on check gift card balance link")
	public void clicks_on_check_gift_card_balance_link() {
	    gfp.balanceLink();
	}

	@When("enters an invalid voucher code and clicks on check balance")
	public void enters_an_invalid_voucher_code_and_clicks_on_check_balance() {
	    gfp.enterCode("1234567890");
	}

	@Then("an error message should be displayed")
	public void an_error_message_should_be_displayed() {
	    Assert.assertTrue(gfp.isErrMsg(), "Invalid voucher code error message not displayed");
	}
}

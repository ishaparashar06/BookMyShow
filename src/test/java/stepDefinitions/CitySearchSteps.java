package stepDefinitions;

import org.openqa.selenium.WebDriver;
import org.testng.Assert;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.CitySearchPage;

public class CitySearchSteps {
	WebDriver driver;
	CitySearchPage csp = new CitySearchPage();
	
	@Given("user opens BookMyShow website and clicks on city search")
	public void user_opens_book_my_show_website_and_clicks_on_city_search() {

	}

	@When("user enters a valid city {string}")
	public void user_enters_a_valid(String string) {
	    csp.search(string);
	}

	@Then("search result should contain {string}")
	public void search_result_should_contain(String string) {
		Assert.assertTrue(csp.cityMatch(string), "City name did not match!");
	}

	@When("user enters invalid city {string}")
	public void user_enters(String string) {
	    csp.search(string);
	}

	@Then("error message should be visible")
	public void error_message_should_be_visible() {
	    Assert.assertTrue(csp.isErrMsg(), "Error message not displayed");
	}

	@When("user selects a city by icon")
	public void user_selects_a_city_by_icon() {
	    csp.selectIcon();
	}

	@Then("city selection should be reflected on home page")
	public void city_selection_should_be_reflected_on_home_page() {
	    Assert.assertTrue(csp.iconCityMatch(), "City couldn't be selected by Icon");
	}

	@When("user clicks on view all cities")
	public void user_clicks_on_view_all_cities() {
	    csp.dropdown();
	}

	@Then("non popular cities should be available in the list")
	public void non_popular_cities_should_be_available_in_the_list() {
	    Assert.assertTrue(csp.isCityList(), "Other Cities list not displayed");
	}
}

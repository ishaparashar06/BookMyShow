package stepDefinitions;

import org.openqa.selenium.WebDriver;
import org.testng.Assert;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.MoviePage;

public class MovieSteps {
	WebDriver driver;
	MoviePage moviepage = new MoviePage();
	
	
	@When("user searches for one of the currently running movies")
	public void user_searches_for_one_of_the_currently_running_movies() {
	    moviepage.movieSearch();
	}

	@Then("results for the same movie are shown")
	public void results_for_the_same_movie_are_shown() {
	    Assert.assertTrue(moviepage.isMovieResult(), "Movie search result is not displayed");
	}

	@Then("movie page ui elements should be visible")
	public void movie_page_ui_elements_should_be_visible() {
	    Assert.assertTrue(moviepage.isUIvisible(), "UI elements not visible");
	}

	@When("user clicks on movies tab")
	public void user_clicks_on_movies_tab() {
	    moviepage.moviesTab();
	}

	@When("clicks on Explore Upcoming Movies link")
	public void clicks_on_explore_upcoming_movies_link() {
	    moviepage.exploreUpcomingMovies();
	}

	@Then("In Cinemas near you link should be visible")
	public void in_cinemas_near_you_link_should_be_visible() {
	    Assert.assertTrue(moviepage.isLinkVisible(), "In Cinemas Near you link not visible");
	}
}

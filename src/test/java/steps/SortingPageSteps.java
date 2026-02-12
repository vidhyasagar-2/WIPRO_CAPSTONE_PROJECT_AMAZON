package steps;



import org.testng.Assert;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

import pages.*;

public class SortingPageSteps {

	HomePage home;
	SearchPage searchpage;
	SortingPage sortpage;
	ProductListingPage productpage;
	
	@Given("Launch Amazon application sort  listing")
	public void launch_amazon_application_sort_listing() {
		home = new HomePage(Hooks.driver);
	     home.openAmazon("https://www.amazon.com/");
	     searchpage=new SearchPage(Hooks.driver);
	     sortpage=new SortingPage(Hooks.driver);
	     productpage=new ProductListingPage(Hooks.driver);
	}
	
	@When("Click on Sort By Button")
	public void click_on_sort_by_button() {
		System.out.println("Clicked on sort button");
	}

	@When("Click on price low to high")
	public void click_on_price_low_to_high() {
		System.out.println("Clicked on price low to high");
	}

	@Then("Verify search result  page are displayed")
	public void verify_search_result_page_are_displayed() {
		Assert.assertEquals(productpage.LowToHigh("Laptop"), true);
	}

	
	@When("Click on Average Customer Review")
	public void click_on_average_customer_review() {
		System.out.println("Clicked on customer review");
		
	}

	@Then("Verify search result displayed as filtered")
	public void verify_search_result_displayed_as_filtered() {
		productpage.CustomerReview("Laptop");
	}
	@When("Click on Sort By button2")
	public void click_on_sort_by_button2() {
		System.out.println("Clicked on sort button");
	
	   
	}

	@When("Click on Sort By Button1")
	public void click_on_sort_by_button1() {
		System.out.println("Clicked on sort button");
	  
	}

	@When("Click on Average Customer Review and LowToHigh")
	public void click_on_average_customer_review_and_low_to_high() {
	          System.out.println("Clicked on lowtohigh and customerreview");
	}

	@Then("Verify search Results displayed as filtered")
	public void verify_search_results_displayed_as_filtered() {
		Assert.assertEquals(productpage.LowToHigh("Laptop"), true);
	}


}

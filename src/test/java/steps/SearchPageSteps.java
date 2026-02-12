package steps;
import org.testng.Assert;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

import pages.*;


public class SearchPageSteps {
	HomePage home;
	SearchPage searchpage;
	SortingPage sortpage;
	
	
	@Given("Launch Amazon application  search")
	public void launch_amazon_application_search() {
		home = new HomePage(Hooks.driver);
	     home.openAmazon("https://www.amazon.com/");
	     searchpage=new SearchPage(Hooks.driver);
	     sortpage=new SortingPage(Hooks.driver);
	}



	@When("Search for <product>")
	public void search_for_product() {
	     home.isSearchAble("Iphone");
	    
	}

	@Then("Verify search results displayed")
	public void verify_search_results_displayed() {
		Assert.assertEquals(searchpage.areResultsDisplayed(), true);
		home.clear();
	}
	@When("Search for valid <product>")
	public void search_for_valid_product() {
		 home.isSearchAble("Iphone");
	}

	@When("Search for invalid <product>")
	public void search_for_invalid_product() {
	    home.isSearchAble("dshbfndbfbkdbkfbdfbkjd");
	}

	@When("Search for  <product> with special characters")
	public void search_for_product_with_special_characters() {
		 home.isSearchAble("@#$%^&*");
	}
   
	
	
	@When("Search for <product> to display")
	public void search_for_product_to_display() {
		home.isSearchAble("Iphone");
	}

	@When("Search for <product> to verify")
	public void search_for_product_to_verify() {
		home.isSearchAble("Iphone");
	}
	
	
	@Then("Verify search results not displayed")
	public void verify_search_results_not_displayed() {
		Assert.assertEquals(searchpage.areResultsDisplayed(), false);
		home.clear();
	}
	@Then("Verify search results  page is displayed")
	public void verify_search_results_page_is_displayed() {
		Assert.assertEquals(searchpage.areResultsDisplayed(), true);
		home.clear();
	}
	@Then("Verify search results not displayed for special")
	public void verify_search_results_page_is_displayed_for_special() {
		Assert.assertEquals(searchpage.areResultsDisplayed(), true);
		home.clear();
	}

	@Then("Verify products are listed based on search keyword")
	public void verify_products_are_listed_based_on_search_keyword() {
		Assert.assertEquals(searchpage.title().contains("Iphone"),true);
		home.clear();
	}
	
}   
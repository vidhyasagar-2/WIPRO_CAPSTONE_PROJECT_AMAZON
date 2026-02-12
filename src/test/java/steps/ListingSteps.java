package steps;

import pages.HomePage;
import pages.SearchPage;
import pages.SortingPage;

import org.testng.Assert;


import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;


public class ListingSteps {
	HomePage home;
	SearchPage searchpage;
	SortingPage sortpage;
	
	@Given("Launch Amazon application  listing")
	public void launch_amazon_application_listing() {
		home = new HomePage(Hooks.driver);
	     home.openAmazon("https://www.amazon.com/");
	     searchpage=new SearchPage(Hooks.driver);
	     sortpage=new SortingPage(Hooks.driver);
	    
	}

	@When("Search for <products>")
	public void search_for_products() throws InterruptedException {
		 home.clear();
		 home.isSearchAble("Laptop");
	
	}

	@Then("Verify search result  page is displayed")
	public void verify_search_result_page_is_displayed() {
		Assert.assertEquals(searchpage.areResultsDisplayed(), true);
		home.clear();
	}
	

	@When("Apply price filter low to high")
	public void apply_price_filter_low_to_high() {
		sortpage.sortByPrice();
	   
	}

	@Then("Verify search results displayed as filtered")
	public void verify_search_results_displayed_as_filtered() {
		Assert.assertEquals(sortpage.verifyprice(),true);
	   
	}

	@When("Apply product filter low to high")
	public void apply_product_filter_low_to_high() {
		
		sortpage.sortByProduct();
	    
	}

	@Then("Verify search products displayed as filtered")
	public void verify_search_products_displayed_as_filtered() {
		Assert.assertEquals(sortpage.verifyproduct(),true);
	}

	@When("Remove Applied filter")
	public void remove_applied_filter() {
		sortpage.sortByPrice();
		sortpage.removeFilter();
	}

	@Then("Verify search products displayed are reset")
	public void verify_search_products_displayed_are_reset() {
		Assert.assertEquals(sortpage.removeBrandFilter(),true);
	   
	}
	}

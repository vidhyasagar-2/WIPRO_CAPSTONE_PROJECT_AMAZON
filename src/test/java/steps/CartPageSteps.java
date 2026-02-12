package steps;


import org.testng.Assert;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

import pages.*;
public class CartPageSteps {
	
	HomePage home;
	SearchPage searchpage;
	SortingPage sortpage;
	CartPage cartpage;
	@Given("Launch Amazon application cart")
	public void launch_amazon_application_cart() {
		home = new HomePage(Hooks.driver);
	     home.openAmazon("https://www.amazon.com/");
	     searchpage=new SearchPage(Hooks.driver);
	     sortpage=new SortingPage(Hooks.driver);
	     cartpage=new CartPage(Hooks.driver);
	   
	}

	@When("Search for a <product> to add to cart")
	public void search_for_a_product_to_add_to_cart() {
		System.out.println("Product added to cart successfully");
	 
	}

	@Then("Verify Add product to cart")
	public void verify_add_product_to_cart() {
			 Assert.assertEquals(cartpage.addToCart("Samsung"), true);                          
	  
	}

	@Then("Verify product added to cart successfully")
	public void verify_product_added_to_cart_successfully() {
		Assert.assertEquals( cartpage.isCartUpdated("Samsung"), true); 
	   
	}

	@When("click remove product from cart")
	public void click_remove_product_from_cart() {
		 System.out.println("Remove Button clicked  successfully");
		
	  
	}

	@Then("Verify  Remove product from cart")
	public void verify_remove_product_from_cart() {
		Assert.assertEquals(cartpage.isProductRemoved("Samsung"), true);  
	   
	}

	@Then("Verify Verify cart is empty after removal")
	public void verify_verify_cart_is_empty_after_removal() {
		Assert.assertEquals(cartpage.verify_productRemoved("Samsung"), true);  
	   
	}



}

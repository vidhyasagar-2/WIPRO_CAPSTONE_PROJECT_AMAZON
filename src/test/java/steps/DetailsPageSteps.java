package steps;


import org.testng.Assert;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

import pages.*;

public class DetailsPageSteps {
	HomePage home;
	SearchPage searchpage;
	SortingPage sortpage;
	ProductDetailsPage productpage;

@Given("Launch Amazon app")
public void launch_amazon_app() {
	home = new HomePage(Hooks.driver);
    home.openAmazon("https://www.amazon.com/");
    searchpage=new SearchPage(Hooks.driver);
    sortpage=new SortingPage(Hooks.driver);
    productpage=new ProductDetailsPage(Hooks.driver);
}

@When("Search for a <product>")
public void search_for_a_product() {
	productpage.search("Samsung");
	 
}

@Then("Verify Product details page")
public void verify_product_details_page() {
	Assert.assertEquals(productpage.validate_product_details_page(),true);   
	
}

@Then("Verify product title is displayed")
public void verify_product_title_is_displayed() {
	Assert.assertEquals(productpage.validateTitle(),true); 
}

@Then("Verify product price is displayed")
public void verify_product_price_is_displayed() {
	Assert.assertEquals(productpage.validatePrice(),true); 
}

@Then("Verify product images are displayed")
public void verify_product_images_are_displayed() {
	Assert.assertEquals(productpage.validateImage(),true); 
}

@Then("Verify product description section is visible")
public void verify_product_description_section_is_visible() {
	Assert.assertEquals(productpage.validateDescription(),true); 
}



}

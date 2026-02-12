package steps;

import org.testng.Assert;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import pages.HomePage;

public class HomePageSteps {
	HomePage home;
@Given("Launch Amazon application")
public void launch_amazon_application() {
	 home = new HomePage(Hooks.driver);
     home.openAmazon("https://www.amazon.com/");
     home.isSearchAble("Iphone");
     }

@Then("Verify Amazon home page loaded")
public void verify_amazon_home_page_loaded() {
	Assert.assertEquals(home.isHomePageLoaded().contains("Amazon"),true);
  
}
@Then("Verify location selection popup handling")
public void verify_location_selection_popup_handling() {
	 home.handleLocationPopup();
     Assert.assertTrue(true);
}

@Then("Verify search box displayed")
public void verify_search_box_displayed() {
	Assert.assertEquals(home.isSearchBoxPresent(),true);
}

@Then("Verify presence of category navigation menu")
public void verify_presence_of_category_navigation_menu() {
	Assert.assertEquals(home.isCategoryMenuPresent(),true);
	
   
}

@Then("Verify presence of banners and deals section")
public void verify_presence_of_banners_and_deals_section() {
	Assert.assertTrue(home.isBannerVisible());
}


}

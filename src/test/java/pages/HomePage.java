package pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class HomePage {

	
	  WebDriver driver;

	    public HomePage(WebDriver driver){
	        this.driver = driver;
	        PageFactory.initElements(driver, this);
	    }
	    
	    
	    @FindBy(xpath = "//input[@id='twotabsearchtextbox']")WebElement SearchBar;
	    @FindBy(xpath = "//a[@id='nav-hamburger-menu']")WebElement NavBar;
	    @FindBy(xpath = "//div[@id='gw-layout']")WebElement Banners;
	    @FindBy(xpath = "//input[@id='nav-search-submit-button']")WebElement SearchButton; 
	    @FindBy(id = "nav-global-location-popover-link")WebElement locationPopup;
	   
	    public void openAmazon(String Url) {
	    	driver.get(Url);
	    }

	    public String isHomePageLoaded(){

	        return driver.getTitle();
	    }
	    public void handleLocationPopup() {
	        if (locationPopup.isDisplayed()) {
	            locationPopup.click();
	        }
	    }

	    public boolean isSearchBoxPresent(){


	        return SearchBar.isDisplayed();
	    }
	    public boolean isCategoryMenuPresent(){

	        return NavBar.isDisplayed();
	    }

	    public boolean isBannerVisible(){
            SearchBar.clear();
            SearchButton.click();
	        return Banners.isDisplayed();
	    }
	    public void isSearchAble(String Product) {
	    	SearchBar.sendKeys(Product);
	    	SearchButton.click();
	    	
	    }
	    public void clear() {
	    	SearchBar.clear();
	    }

	   
	
}
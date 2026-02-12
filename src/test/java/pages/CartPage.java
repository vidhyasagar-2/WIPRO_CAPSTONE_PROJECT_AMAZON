package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CartPage {
	  WebDriver driver;
	 public CartPage(WebDriver driver){
	        this.driver = driver;
	        PageFactory.initElements(driver, this);
	    }
	 @FindBy(xpath = "//input[@id='twotabsearchtextbox']")WebElement SearchBar;
	 @FindBy(xpath = "//input[@id='nav-search-submit-button']")WebElement SearchButton; 
	 @FindBy(xpath = "(//h2[contains(@class,'a-size-medium a-spacing-none')])[1]")WebElement FirstProduct;
	 @FindBy(xpath = "//input[@id='add-to-cart-button']")WebElement addToCart;
	 @FindBy(xpath = "//span[@class='a-icon a-icon-small-trash']")WebElement removeFromCart;
	 @FindBy(id = "nav-cart")WebElement cartIcon;

	 By cartCount = By.id("nav-cart-count");
	 
	 public Boolean addToCart(String Product) {
		 SearchBar.clear();
		 SearchBar.sendKeys(Product);
         SearchButton.click();
         FirstProduct.click();
         return addToCart.isDisplayed();
	    }

	    public boolean isCartUpdated(String Product) {
	    	SearchBar.clear();
			 SearchBar.sendKeys(Product);
	         SearchButton.click();
	         FirstProduct.click();
	         addToCart.click();
	        
	        return driver.getPageSource().contains("Added to Cart")
	            || driver.findElements(cartCount).size() > 0;
	    }
	    public Boolean isProductRemoved(String Product) {
	    	SearchBar.clear();
			 SearchBar.sendKeys(Product);
	         SearchButton.click();
	         FirstProduct.click();
	         addToCart.click();
	    	 return removeFromCart.isDisplayed();
	    }
	    public Boolean verify_productRemoved(String Product) {
	    	SearchBar.clear();
			 SearchBar.sendKeys(Product);
	         SearchButton.click();
	         FirstProduct.click();
	         addToCart.click();
	         removeFromCart.click();
	    	   cartIcon.click();
	    	    return driver.getPageSource().contains("Your Amazon Cart is empty")
	    	        || driver.getPageSource().contains("No items selected")
	    	        || driver.getPageSource().contains("was removed from Shopping Cart");
	    }

}
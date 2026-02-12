package pages;

import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ProductListingPage {
	
	
	  WebDriver driver;
	  List<Integer> price;
	 public ProductListingPage(WebDriver driver){
	        this.driver = driver;
	        PageFactory.initElements(driver, this);
	    }
	 @FindBy(xpath = "//span[@id='a-autoid-0-announce']")WebElement SortBy;
	 @FindBy(xpath = "//a[@id='s-result-sort-select_1']")WebElement SortByPriceLowToHigh;
	 @FindBy(xpath = "//a[@id='s-result-sort-select_3']")WebElement SortByPriceCustomerReview;
	 @FindBy(xpath = "//input[@id='twotabsearchtextbox']")WebElement SearchBar;
	 @FindBy(xpath = "//input[@id='nav-search-submit-button']")WebElement SearchButton; 
	 By verifyPrice = By.xpath("//span[@class='a-price-whole']");
	 
	 public Boolean LowToHigh(String Product) {
		 SearchBar.clear();
		 SearchBar.sendKeys(Product);
         SearchButton.click();
		 SortBy.click();
		 SortByPriceLowToHigh.click();
		 price = new ArrayList<>();

	        List<WebElement> priceElement = driver.findElements(verifyPrice);
	        for (WebElement a : priceElement) {
	            String value = a.getText().replace(",", "").trim();
	            price.add(Integer.parseInt(value));
	        }

	        for (int i = 0; i < price.size() - 1; i++) {
	            if (price.get(i) > price.get(i + 1)) {
	            	
	                return false;
	            }
	        }
	        return true;
		 
	 }
	 public void CustomerReview(String Product) {
		 SearchBar.clear();
		 SearchBar.sendKeys(Product);
         SearchButton.click();
		 SortBy.click();
		 SortByPriceCustomerReview.click();
		 
		 
	 }
	 
		 
	 

}
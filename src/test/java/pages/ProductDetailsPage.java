package pages;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ProductDetailsPage {

	  WebDriver driver;
	  List<WebElement> liElements ;
	  List<WebElement>products;
	 public ProductDetailsPage(WebDriver driver){
	        this.driver = driver;
	        PageFactory.initElements(driver, this);
	    }
	
	 By ulElement = By.xpath("//ul[@class='a-unordered-list a-vertical a-spacing-mini']");
	 By ProductsList = By.xpath("//div[@data-component-type='s-search-result']");
	 @FindBy(xpath = "//input[@id='twotabsearchtextbox']")WebElement SearchBar;
	 @FindBy(xpath = "//input[@id='nav-search-submit-button']")WebElement SearchButton; 
	 @FindBy(xpath = "(//h2[contains(@class,'a-size-medium a-spacing-none')])[1]")WebElement FirstProduct;
	 @FindBy(xpath = "//span[@id='productTitle']")WebElement Title; 
	 @FindBy(xpath = "//img[@id='landingImage']")WebElement Image;
	 @FindBy(xpath = "//span[contains(@class,'a-price aok-align-center')]")WebElement Price;
	 @FindBy(xpath = "//div[@id='ppd']")WebElement Validate_page;
	 public Boolean validateTitle() {
		
         return Title.isDisplayed();
         
		 
	 }
	 public void search(String Product) {
		 SearchBar.clear();
		 SearchBar.sendKeys(Product);
         SearchButton.click();
         FirstProduct.click();
	 }
	 public Boolean validatePrice() {
		
         return Price.isDisplayed();
	
	 }
	 public Boolean validateImage() {
	
         return Image.isDisplayed();
         
		 
	 }
	 public Boolean validate_product_details_page() {
         return Validate_page.isDisplayed();
		 
	 }
	 public Boolean validateDescription(){
		 liElements = driver.findElement(ulElement).findElements(By.tagName("li"));
		 if(liElements.size()>0) {
			 return true;
			 
		 }
		 else {
			 return false;
		 } 
	 }

}
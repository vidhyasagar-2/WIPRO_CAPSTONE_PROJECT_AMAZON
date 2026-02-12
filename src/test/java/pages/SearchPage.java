package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;


public class SearchPage {
	
	
	  WebDriver driver;

	 public SearchPage(WebDriver driver){
	        this.driver = driver;
	        PageFactory.initElements(driver, this);
	    }
	 By results = By.xpath("//div[@data-component-type='s-search-result']");
	 @FindBy(xpath="//span[@class='a-color-state a-text-bold']")WebElement Title;

	    public boolean areResultsDisplayed() {
	    	 return driver.findElements(results).size() > 0;
	    }
	    public String title() {
	    	return  Title.getText();
	    }


	  
}
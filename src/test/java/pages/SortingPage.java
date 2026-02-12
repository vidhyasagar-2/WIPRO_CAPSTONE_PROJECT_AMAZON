  package pages;

import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class SortingPage {

    WebDriver driver;
    HomePage home;
	SearchPage searchpage;
	SortingPage sortpage;
	

    public SortingPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    @FindBy(xpath = "//span[contains(text(),'₹')]")
    WebElement sort_By_Price;

    @FindBy(xpath = "//span[contains(text(),'ASUS')]")
    WebElement sort_By_Product;

    By verifyPrice = By.xpath("//span[@class='a-price-whole']");
    By productTitles = By.xpath("//h2[contains(@class,'a-size-medium')]");
    By clearFilter = By.xpath("//span[contains(text(),'Clear')]");
    By productPrices = By.cssSelector("span.a-price-whole");

    List<Integer> price;
    List<String> title;

    public void sortByPrice() {
        sort_By_Price.click();
    }

    public void sortByProduct() {
        sort_By_Product.click();
    }

    public Boolean verifyprice() {
        price = new ArrayList<>();

        List<WebElement> priceElement = driver.findElements(verifyPrice);
        for (WebElement a : priceElement) {
            String value = a.getText().replace(",", "").trim();
            price.add(Integer.parseInt(value));
        }

        for (int p : price) {
            if (p > 27500) {
                return false;
            }
        }
        return true;
    }

    public Boolean verifyproduct() {
        List<WebElement> productTitle = driver.findElements(productTitles);

        for (WebElement h2 : productTitle) {
            String text = h2.getText().toUpperCase();
            if (text.contains("ASUS")) {
                return true;
            }
        }
        return false;
    }

//    public void removeFilter() {
//        List<WebElement> clearButtons = driver.findElements(clearFilter);
//        if (!clearButtons.isEmpty()) {
//            clearButtons.get(0).click();
//        }
//    }
    public void removeFilter(){
        
        driver.findElement(By.id("twotabsearchtextbox")).clear();
        driver.findElement(By.id("twotabsearchtextbox")).sendKeys("samsung phone");

     
        driver.findElement(By.id("nav-search-submit-button")).click();
    }
//    public Boolean removeBrandFilter() {
//        price = new ArrayList<>();
//
//        List<WebElement> priceElement = driver.findElements(verifyPrice);
//        for (WebElement a : priceElement) {
//            String value = a.getText().replace(",", "").trim();
//            price.add(Integer.parseInt(value));
//        }
//
//        for (int p : price) {
//            if (p < 27500) {
//                return true;
//            }
//        }
//        return false;
//    }
    public boolean removeBrandFilter(){
        return driver.findElements(productPrices).size() > 0;
    }
}
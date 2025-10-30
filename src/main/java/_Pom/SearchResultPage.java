package _Pom;

import java.io.IOException;
import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;
import org.testng.Reporter;

import utility.Utility;

public class SearchResultPage 
{
	 @FindBy(xpath = "//div[@class='_75nlfW']//div[@class='KzDlHZ'][1]") private List<WebElement> searchResults;
	
	 @FindBy(xpath = "//div[@class='sHCOk2']//div[3]")  private WebElement lowToHighPriceFilter;

	 
	 public SearchResultPage (WebDriver driver)
	 {
	 	
		 PageFactory.initElements(driver, this);
	 	
	 }
	 
	 public void ResultDisplay(WebDriver driver) throws IOException
	 {
		 Utility.wait(driver, 1000);
		 
		 Assert.assertFalse(searchResults.isEmpty(), "No Results , TC is Faild");
		 
		 Reporter.log("Search Results are Display , TC is Pass");
	 
	 }
	 
	 public void Sort(WebDriver driver)
	 {
	//	 driver.get("https://www.flipkart.com/search?q=Iphone%2016&otracker=search&otracker1=search&marketplace=FLIPKART&as-show=off&as=off");
		 
		 
		 lowToHighPriceFilter.click();
		 
	 }
	 
	 public void clickFirstResult()
	    {
	        searchResults.get(0).click();
		
	    }
	 
}


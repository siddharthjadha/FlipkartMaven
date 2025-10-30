package _Pom;

import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;
import org.testng.Reporter;

import utility.Utility;

public class ProductDetailPage 
{
	  @FindBy(xpath = "//span[@class='VU-ZEz']") private WebElement productTitle;
	 
	  @FindBy(xpath = "//button[@class='QqFHMw vslbG+ In9uk2']") private WebElement addToCartButton;
	
	  public ProductDetailPage (WebDriver driver)
	  {
		  
		  PageFactory.initElements(driver, this);
		  
	  }
	
	  public void getProductTitle(WebDriver driver) throws EncryptedDocumentException, IOException
	    {
	
		  driver.get(Utility.PropertiesData("productDetailURl"));
		 
		Utility.wait(driver, 1000);
		  
		String expected =  Utility.PropertiesData("ProductTital");
		
		String actual = productTitle.getText();
		
		Assert.assertEquals(expected, actual ,"Product Tital not match , TC is fail");
		
		Reporter.log("Product Tital match , TC is Pass", true);

	    }
	    

	    public void clickAddToCart() 
	    {
	        addToCartButton.click();
	      
	        
	    }
	

}

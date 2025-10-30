package _Pom;

import java.io.IOException;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;
import org.testng.Reporter;

import utility.Utility;

public class CartPage 
{

	 @FindBy(xpath = "//div[@class='_8X-K8p']") private WebElement cartItem;

	    public CartPage(WebDriver driver) 
	    {
	        PageFactory.initElements(driver, this);
	    }

	    public void isItemInCart(WebDriver driver) throws IOException 
	    {
	    	driver.get(Utility.PropertiesData("AddToCartURL"));
	    	
	    	 Utility.wait(driver, 1000);
	    
	    	Assert.assertTrue(cartItem.isDisplayed(), "Cart is Empty , TC is Fail");
	    	
	    	Reporter.log("Cart is not empty , TC is pass", true);
	    	
	    }
	
}

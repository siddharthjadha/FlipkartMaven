package test;

import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import _Pom.CartPage;
import _Pom.HomePage;
import _Pom.ProductDetailPage;
import _Pom.SearchResultPage;
import base.Base;
import utility.Utility;


public class FlipkartTest extends Base
{
 
	HomePage home ;
	SearchResultPage search ;
	ProductDetailPage detail ;
	CartPage cart ;
	
	@BeforeClass
	public void lunchBrowser() throws IOException
	{
		launchFlipkart();
		
		home = new HomePage(driver);
		search = new SearchResultPage(driver);
		detail = new ProductDetailPage(driver);
		cart = new CartPage(driver);
		
	}
	
	@Test (priority = 0)
	public void validateTital() throws EncryptedDocumentException, IOException
	{
		
		home.TitalVerivrification(driver);

		String product = Utility.PropertiesData("Product");
		
		home.searchForProduct(product);
		
	}
	
	@Test (priority = 1)
	public void searchresults() throws IOException
	{
		
		search.ResultDisplay(driver);
		search.Sort(driver);
		search.clickFirstResult();
		
		
	}
	
	@Test (priority = 2)
	public void ProductTital() throws EncryptedDocumentException, IOException
	{
		
		detail.getProductTitle(driver);
		
		detail.clickAddToCart();
		
	}
	
	@Test(priority = 3)
	public void CartItams() throws IOException
	{
		
		cart.isItemInCart(driver);
			
	}
	
	
	@AfterClass
	public void closeBrowser() throws InterruptedException
	{
		
		closingBrowser(driver);
		
	}
	

}

package _Pom;

import static org.testng.Assert.assertEquals;

import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.Reporter;

import utility.Utility;

public class HomePage 
{
	 
	 @FindBy(xpath = "//button[@class='_2iLD__']") private WebElement searchButton;
	 
	 @FindBy(xpath = "//input[@class='Pke_EE']") private WebElement searchBar;
	
	public HomePage (WebDriver driver)
	
	{
		
		PageFactory.initElements(driver, this);
		
		
	}
	
	public void TitalVerivrification(WebDriver driver) throws EncryptedDocumentException, IOException
	{
        String expectedTital = Utility.PropertiesData("PageTital");
		
		String actualTital = driver.getTitle();
		
		if(expectedTital.equals(actualTital))
		{
			
			System.out.println("Expected tital match actual , TC is pass");
		}
		else
		{
			
			System.out.println("Expected tital not match actual , TC is fail");
		}
		
		assertEquals(expectedTital, actualTital,"Expected tital not match actual , TC is fail");
		
		Reporter.log("Expected tital match actual , TC is pass");
		
		
		
	}
	
	public void searchForProduct(String Product)
	{
		
		searchBar.sendKeys(Product);
		searchButton.click();
		
	}
	
	
	
	
	
	

}

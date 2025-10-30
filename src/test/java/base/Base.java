package base;

import java.io.IOException;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.Reporter;
import org.testng.annotations.Parameters;

import utility.Utility;

public class Base
{
	
	protected WebDriver driver ;
	
	
	public void launchFlipkart() throws IOException 
	{	      
		driver= new ChromeDriver(); 
		
		driver.manage().window().maximize();
	
		driver.get(Utility.PropertiesData("URL"));  
		
		Reporter.log("Launching browser",true); 
		
		Utility.wait(driver, 1000); 
		
		
	} 
	
	@Parameters("browserName")
	public void CrossBrowser(String browserName)
	{
		
		if(browserName.equals("chrome"))
		{
			driver= new ChromeDriver(); 
			
			driver.manage().window().maximize();
		
			driver.get("https://www.flipkart.com/");  
			
			Utility.wait(driver, 1000); 
		
			Reporter.log("Launching browser",true); 
			
		}
		else if(browserName.equals("edge"))
		{
			driver= new EdgeDriver(); 
			
			driver.manage().window().maximize();
		
			driver.get("https://www.flipkart.com/");  
			
			Utility.wait(driver, 1000); 
		
			Reporter.log("Launching browser",true); 
			
			
		}
		
		
	}
	
	
	public static void closingBrowser(WebDriver driver) throws InterruptedException 
	{
	
		Utility.wait(driver, 500); 
	
		driver.close();
		
		driver.quit();

		Reporter.log("closing browser", true); 
}
	
	
}

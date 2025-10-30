package utility;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.io.FileHandler;
import org.testng.Reporter;

public class Utility 
{
	
	
	public static String ExcelData(int row, int cell) throws EncryptedDocumentException, IOException
	{
		File myfile = new File("C:\\Users\\sidja\\Downloads\\Sheet1.xlsx");
		
		Sheet sheet = WorkbookFactory.create(myfile).getSheet("Sheet1");
		
		String value = sheet.getRow(row).getCell(cell).getStringCellValue();
		
		Reporter.log("entering data from excel", true);
		
		return value;
	}
	
	public static String PropertiesData(String key) throws IOException
	{
		
		Properties prop = new Properties();
		
		FileInputStream file = new FileInputStream("C:\\Users\\sidja\\eclipse-workspace\\MavenProject\\FlipkartData.properties");
		
		prop.load(file);
		
		String value = prop.getProperty(key);
		
		return value;
		
		
	}
	
	
	
	
	public static void Screenshot(WebDriver driver , String fileName) throws IOException 
	{
	
		File  src = ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
	
		File dest = new File("C:\\Users\\sidja\\Downloads\\New folder"+fileName+".png");
		
	    FileHandler.copy(src, dest);
	
	    Reporter.log("ScreenShot Takeing", true);
	    
	}
	
	public static void ScrollingToElement(WebDriver driver ,WebElement element )
	{
		JavascriptExecutor js = ((JavascriptExecutor)driver);
		
		js.executeScript("arguments[0].scrollIntoView(true)", element);
		
		Reporter.log("scrolling into view " + element.getText() , true);
		
		
	}
	
	public static void wait(WebDriver driver, int waittime)
	{
		
		driver.manage().timeouts().implicitlyWait(Duration.ofMillis(waittime));
		
		Reporter.log("waiting for "+waittime+"milis",true); 
		
	}
	
}

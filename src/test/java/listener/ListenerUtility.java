package listener;

import java.io.IOException;

import org.testng.ITestListener;
import org.testng.ITestResult;
import org.testng.Reporter;

import base.Base;
import utility.Utility;

public class ListenerUtility extends Base implements ITestListener
{
	
	public void onTestSuccess(ITestResult result)
	{
		String methodName = result.getName(); 
		  
		Reporter.log("TC "+methodName+" is completed successfuly",true);
		
	}
	
	public void onTestFail(ITestResult result)
	{
		
		Reporter.log("TC "+result.getName()+" is fail",true);
		
		try
		{
			Utility.Screenshot(driver, result.getName());
		}
		catch(IOException e)
		{
			e.printStackTrace();
			
		}
		
	}
	
	public void onTestSkipped(ITestResult result)  
	{ 
		
	
		Reporter.log("TC "+result.getName()+" is skipped please check",true);
	
	}
	

}

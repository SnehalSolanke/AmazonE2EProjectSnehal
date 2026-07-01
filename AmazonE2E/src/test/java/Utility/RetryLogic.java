package Utility;

import org.testng.IRetryAnalyzer;
import org.testng.ITestResult;

public class RetryLogic implements IRetryAnalyzer
{
     int initialCount=0;
     int retryCount=0;
	
	
	@Override
	public boolean retry(ITestResult result) 
	{
		if(initialCount<retryCount)
		{
			retryCount++;
			return true;
		}
					
		return false;
	}

}

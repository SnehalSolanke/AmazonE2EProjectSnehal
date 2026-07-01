package Utility;

import java.io.File;
import java.io.IOException;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.io.FileHandler;
import org.testng.ITestListener;
import org.testng.ITestResult;

public class ListenerLogic implements ITestListener{
	         public static WebDriver driver;

			 @Override
			 public void onTestSuccess(ITestResult result) {
				ITestListener.super.onTestSuccess(result);
				TakesScreenshot ts = (TakesScreenshot) driver;
				File Source = ts.getScreenshotAs(OutputType.FILE);
				File destination = new File("C:\\AutomationTraining\\AmazonE2E\\test-output\\Screenshot\\Pass\\TestCase1.png");
				try {
					FileHandler.copy(Source, destination);
				} catch (IOException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
			 }

			 @Override
			 public void onTestFailure(ITestResult result) {
			 ITestListener.super.onTestFailure(result);
			 TakesScreenshot ts= (TakesScreenshot)driver;
			 File Source = ts.getScreenshotAs(OutputType.FILE);
			 File destination = new File("C:\\AutomationTraining\\AmazonE2E\\test-output\\Screenshot\\Fail\\TestCase2.png");
			 try {
				FileHandler.copy(Source, destination);
			} catch (IOException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			 
			 }
	         
	         
	        

}

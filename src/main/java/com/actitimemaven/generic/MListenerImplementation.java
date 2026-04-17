package com.actitimemaven.generic;

import java.io.File;
import java.io.IOException;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

public class MListenerImplementation extends MBaseclass implements ITestListener {

	@Override
	public void onTestStart(ITestResult result) {
		String res = result.getName();
		TakesScreenshot t=(TakesScreenshot) driver;
		
		 File src = t.getScreenshotAs(OutputType.FILE);
		  File dst = new File("./Screenshot/"+res+".png");
		  
		  try 
		  {
			FileUtils.copyFile(src, dst);
		} 
		  catch (IOException e)
		  {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

	@Override
	public void onTestSuccess(ITestResult result)
	{    
		
		String res = result.getName();
		TakesScreenshot t=(TakesScreenshot) driver;
		
		 File src = t.getScreenshotAs(OutputType.FILE);
		  File dst = new File("./Screenshot/"+res+".png");
		  
		  try 
		  {
			FileUtils.copyFile(src, dst);
		} 
		  catch (IOException e)
		  {
			
		}
		
	}

	@Override
	public void onTestFailure(ITestResult result)
	{
		String res = result.getName();
		TakesScreenshot t=(TakesScreenshot) driver;
		
		 File src = t.getScreenshotAs(OutputType.FILE);
		  File dst = new File("./Screenshot/"+res+".png");
		  
		  try 
		  {
			FileUtils.copyFile(src, dst);
		} 
		  catch (IOException e)
		  {
			
		}
		 
	}

	@Override
	public void onTestSkipped(ITestResult result) 
	{
		String res = result.getName();
		TakesScreenshot t=(TakesScreenshot) driver;
		
		 File src = t.getScreenshotAs(OutputType.FILE);
		  File dst = new File("./Screenshot/"+res+".png");
		  
		  try 
		  {
			FileUtils.copyFile(src, dst);
		} 
		  catch (IOException e)
		  {
			
		}
		
		  
		
	}

	@Override
	public void onTestFailedButWithinSuccessPercentage(ITestResult result) 
	{
		
	}

	@Override
	public void onTestFailedWithTimeout(ITestResult result)
	{
		
	}

	@Override
	public void onStart(ITestContext context)
	{
		
	
		
	}

	@Override
	public void onFinish(ITestContext context)
	{
		
	}
	
	

}

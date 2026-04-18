package com.actitimemaven.testscripts;

import org.testng.annotations.Listeners;

import org.testng.annotations.Test;

import java.io.IOException;
import java.time.Duration;

import org.apache.poi.EncryptedDocumentException;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Reporter;
import org.testng.annotations.Test;

import com.actitimemaven.generic.MFileLib;
import com.actitimemaven.generic.MGenrandomnumber;
import com.actitimemaven.pom.HomePageM;
import com.actitimemaven.pom.TasklistM;
import com.actitimemaven.generic.MBaseclass;

@Listeners(com.actitimemaven.generic.MListenerImplementation.class)
public class newcustmodule extends MBaseclass{
	@Test
	public void createcustomer() throws InterruptedException, EncryptedDocumentException, IOException
	{
		Reporter.log("Creating new customer",true);
		
		
	MFileLib f=new MFileLib();
	
	
    String custName = f.readexceldata("Sheet1", 1, 4);
    int num = MGenrandomnumber.getRandomNum();
    String finalCustName = custName + num;
    String custDesc = f.readexceldata("Sheet1", 1, 5);
    
    // CREATING AN OBJECT OF HOME PAGE AND CALLING THE REQUIRED NON-STATIC METHODS PRESENT IN HOME PAGE//
    HomePageM h =  new HomePageM(driver);
    Thread.sleep(2000);
   
    // CALLING THE GETTSKBTN AND PERFORMING ACTION ON IT//
    h.getTskbtn().click();
    Thread.sleep(2000);
    
 // CREATING AN OBJECT OF TASKLIST PAGE AND CALLING THE REQUIRED NON-STATIC METHODS PRESENT IN TASKLIST PAGE//
 	TasklistM t=new TasklistM(driver);
 	Thread.sleep(2000);
 	
 	
	// CALLING THE GETADDNEWBTN AND PERFORMING ACTION ON IT//
	t.getAddnewbtn().click();
	Thread.sleep(1000);
	
	 // CALLING THE GETNEWCUSTBTN() AND PERFORMING ACTION ON IT//
	t.getNewcustbtn().click();
	Thread.sleep(1000);
	
	// CALLING THE GETENTERCUSTNAMETBX AND ENTERING THE CUSTOMER NAME //
//	t.getEntercustnametbx().sendKeys("HDFC_0001");
//	Thread.sleep(1000);
	
	t.getEntercustnametbx().sendKeys(finalCustName);
	Thread.sleep(1000);
	
// CALLING THE GETCUSTDESCTBXTBX AND ENTERING THE CUSTOMER DESCRIPTION //
//	t.getCustdesctbx().sendKeys("BANKING PROJECT");
//	Thread.sleep(1000);
	
	t.getCustdesctbx().sendKeys(custDesc);
	Thread.sleep(1000);
	
	 // CALLING THE GETACTIVDDCUSTBTN AND PERFORMING ACTION ON IT//
	t.getActivcustDD().click();
	Thread.sleep(1000);
	
	// CALLING THE GETSELECTCUSTBTN ,SELCTING THE CUSTOMER AND PERFORMING ACTION ON IT//
	t.getSelactcustbtn().click();
	Thread.sleep(1000);
	
	//  CALLING THE GETCREATECUSTBTN AND PERFORMING THE ACTION ON IT //
	t.getCreatecustbtn().click();
	Thread.sleep(3000);
	
String actualCust = t.getActualCustomerName().getText();
//Thread.sleep(3000);
//Assert.assertEquals(actualCust, custName);
//Reporter.log("Customer successfully created",true);

WebDriverWait  wait=new WebDriverWait(driver, Duration.ofSeconds(10));
wait.until(ExpectedConditions.textToBePresentInElement(t.getActualCustomerName(),custName));

//	t.getLogOutBtn().click();
	}
}


	


    


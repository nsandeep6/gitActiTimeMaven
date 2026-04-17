package com.actitimemaven.pom;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class HomePageM {
	
	
	// DECLARTION//
	@FindBy(xpath="//div[text()='TASKS']")
	private WebElement tskbtn;
	
	// DECLARTION//
	@FindBy(id="logoutLink")
	private WebElement logout;
	
	//INTIALIZATION// CONSTRUCTOR NAME SHOULD BE SAME AS CLASS NAME//
	public HomePageM(WebDriver driver)
	{
		PageFactory.initElements(driver,this);
		
	}
	
	// BUSSINESS LOGIC--UTLIZATION//
	public WebElement getTskbtn() {
		return tskbtn;
	}

	public WebElement getLogout() {
		return logout;
	
	}	  

}

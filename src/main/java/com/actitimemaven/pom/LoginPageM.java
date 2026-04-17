package com.actitimemaven.pom;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

// NUMBER OF POM CLASS IS EQUAL TO THE NUMBER OF WEBPAGES //
public class LoginPageM {
	
	// DECLARTION//
	@FindBy(id="username")
	private WebElement unTbx;
	
	// DECLARTION//
	@FindBy(name="pwd")
	private WebElement pwTbx;
	
	// DECLARTION//
	@FindBy(xpath="//div[text()='Login ']")
	private WebElement lgBtn;

	// INTIALIZATION//CONSTRUCTOR FOR NON STATIC MEMEBRS//
    public LoginPageM(WebDriver driver)
    {
    	PageFactory.initElements(driver,this);
    }
    
    //BUSSINESS LOGIC // UTILIZATION //
    public void setlogin(String un,String pw)
    {
    	unTbx.sendKeys(un);
    	pwTbx.sendKeys(pw);
    	lgBtn.click();
    }
}

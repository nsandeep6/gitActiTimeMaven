package com.actitimemaven.pom;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class TasklistM {
	
		// DECLARTION//
		@FindBy(xpath="//div[text()='Add New']")
		private WebElement addnewbtn;
		
		// DECLARTION//
		@FindBy(xpath="//div[text()='+ New Customer']")
		private WebElement newcustbtn;
		
		// DECLARTION//
		@FindBy(id="customerLightBox_nameField")
		private WebElement entercustnametbx;
		
		// DECLARTION//
		@FindBy(id="customerLightBox_descriptionField")
		private WebElement custdesctbx;
		
		// DECLARTION//
		@FindBy(xpath="//button[contains(text(),'active customer')]")
		private WebElement activcustDD;
		
		// DECLARTION//
		@FindBy(xpath="//a[text()='Our Company']")
		private WebElement selactcustbtn;
		
		// DECLARTION//
		@FindBy(xpath="//span[contains(text(),'Create Customer')]")
		private WebElement createcustbtn;
		
		// DECLARTION//GETTING THE ACTUAL NAME OF THE CREATED CUSTOMER//
	@FindBy(xpath="//div[@class='navigationLinks']/../div[@class='title ellipsis']")
	private WebElement actualCustomerName;
		
		//INTIALIZATION// CONSTRUCTOR NAME SHOULD BE SAME AS CLASS NAME//
		public TasklistM(WebDriver driver)
		{
			PageFactory.initElements(driver,this);
		}
		
		
		
		// UTILIZATION//
	    

		public WebElement getAddnewbtn() {
			return addnewbtn;
		}

		public WebElement getNewcustbtn() {
			return newcustbtn;
		}

		public WebElement getEntercustnametbx() {
			return entercustnametbx;
		}

		public WebElement getCustdesctbx() {
			return custdesctbx;
		}

		public WebElement getActivcustDD() {
			return activcustDD;
		}

		public WebElement getSelactcustbtn() {
			return selactcustbtn;
		}
		
		public WebElement getCreatecustbtn() {
			return createcustbtn;
		}
		
	public WebElement getActualCustomerName() {
		return actualCustomerName;
	}
	
	}


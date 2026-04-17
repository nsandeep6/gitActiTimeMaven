package com.actitimemaven.generic;

import java.io.IOException;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Reporter;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;

import com.actitimemaven.pom.HomePageM;
import com.actitimemaven.pom.LoginPageM;

public class MBaseclass 
{
	
public static WebDriver driver ;// GLOBAL VARIABLE//

@BeforeTest
	public void OpenBrowser()
{       
	    Reporter.log("OpenBrowser", true);
		driver= new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		
  }

@BeforeMethod
	public void login() throws IOException, InterruptedException 
	{   
	
	    Reporter.log("login", true);
		MFileLib f=new MFileLib(); // CREATING AN OBJECT//
		
		// READING THE DATA FROM PROPERTY FILE //
		String url = f.readpropdata("URL");		
		String un = f.readpropdata("USERNAME");
		String pw = f.readpropdata("PASSWORD");
		driver.get(url);
		
		// READING THE DATA FROM EXCEL FILE //
//		String un=f.readexceldata("Sheet1", 1, 1);// username--admin//
//		String pw=f.readexceldata("Sheet1", 1, 2);// password-manager//
		
		LoginPageM l= new LoginPageM(driver);
		Thread.sleep(2000);
		l.setlogin(un, pw);
		
//		driver.findElement(By.id("username")).sendKeys("admin");
//		driver.findElement(By.name("pwd")).sendKeys("manager");
//		driver.findElement(By.xpath("//div[text()='Login ']")).click();
		
		Thread.sleep(2000);
	    
		
		
	
  }

@AfterMethod
   public void logout ()
   {
	Reporter.log("Logout", true);
	HomePageM h=new HomePageM(driver);
	h.getLogout().click();

   }

@AfterTest
public void closeBrowser()
{
	Reporter.log("closeBrowser", true);
	driver.quit();
}


}

package pages;

import java.io.FileInputStream;
import java.util.Properties;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class CommonFunctions_Page 

{
	public static WebDriver driver;
	public static WebDriverWait wait;
	
	
	 Actions act= new Actions(driver);

	//constructor for page class
	 
		 Properties pf= new Properties();
	     FileInputStream fi;
	     {
			try {
				fi = new FileInputStream("PropertyFiles/propertyFiles.properties");
				pf.load(fi);
			} catch (Throwable t) 
			{
				t.printStackTrace();
			}
		
		} 
	     
	     // launch app
	     public void launchApp(String url)
	    	 {
	    	 
	    	     System.setProperty("webdriver.chrome.driver", "chromedriver.exe");
	    	     driver = new ChromeDriver();
	    	     driver.manage().deleteAllCookies();
	    	     driver.manage().window().maximize();
	    		 driver.manage().timeouts().implicitlyWait(20, TimeUnit.SECONDS);
	    		 driver.findElement(By.xpath(pf.getProperty("url")));
	    	 }
	     
	     
	  // Constructors
	     public  CommonFunctions_Page (WebDriver driver)
	     {
	    	CommonFunctions_Page.driver= driver;
	    	CommonFunctions_Page.wait= new WebDriverWait(driver, 10);
	     }
	     
	     public void loginFucntion(String username, String password) 
	     {
	    	 WebElement enterUsername = driver.findElement(By.xpath(pf.getProperty("UsernameLocator")));
	    	 enterUsername.sendKeys(username);
	    	 
	    	 WebElement enterPassword = driver.findElement(By.xpath(pf.getProperty("PasswordLocator")));
	    	 enterPassword.sendKeys(password);
	    	 
	    	 WebElement loginBtn= driver.findElement(By.xpath(pf.getProperty("LoginBtnLocator")));
	      	loginBtn.click();
	      
	     }
	     
	     public void submitForOthers() 
	     {
	     	WebElement submitBtn= driver.findElement(By.xpath(pf.getProperty("SubmitBtnOther")));
	     	submitBtn.click();
	     }
	     public void submitForApprover()
	     {
	    	 WebElement submitApprover= driver.findElement(By.xpath(pf.getProperty("SubmitBtnApprover")));
	    	 submitApprover.click();
		    wait.until(ExpectedConditions.visibilityOf(submitApprover));

	     }
	  // arrow button
	     public void clickArrowBtn()
	     {
	     	WebElement arrowBtn= driver.findElement(By.xpath(pf.getProperty("ArrowBtn")));
	         act.moveToElement(arrowBtn).click().perform();
	     }
	     
	    
	     // add data button
	     public void addData()
	     {
	    	 WebElement AddData = driver.findElement(By.xpath(pf.getProperty("AddData")));
	    	 act.moveToElement(AddData).click().perform();
	     }
	    	 
	     public void logoutFunction()
	     {
	     	WebElement userIcon= driver.findElement(By.xpath(pf.getProperty("UserIconBtn")));
	     	userIcon.click();
	     	
	     	WebElement clickLogout = driver.findElement(By.xpath(pf.getProperty("LogoutBtnLocator")));
	     	clickLogout.click();
	     }
	
}

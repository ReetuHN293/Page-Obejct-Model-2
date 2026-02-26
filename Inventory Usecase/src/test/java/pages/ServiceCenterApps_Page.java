package pages;

import java.io.FileInputStream;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import pageFactory.driverFactory;

public class ServiceCenterApps_Page
{
	public  static WebDriver driver;
	
	 public static  WebDriverWait wait;
	  
	  Actions act= new Actions(driver);
 
	//constructor for page class
	  public ServiceCenterApps_Page (WebDriver driver, int timeoutInSeconds)
	     {
	    	ServiceCenterApps_Page.driver= driver;
	    	ServiceCenterApps_Page.wait= new WebDriverWait(driver, 10);
	     }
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
	     
	     public void loginPageforServiceCenter() 
	     {
	    	 String loginPageforServiceCenter= driver.getCurrentUrl();
	     	 if(loginPageforServiceCenter.contains("menuforms"))
	     	 {
	     		 System.out.println("Logged in as Service Center");
	     	 }
	     }
	     
	     //methods for receipt
	     public void raiseMaintenanceReceipt()
	     {
	    	 WebElement MaintenanceReceipt = driver.findElement(By.xpath("(//button[@type='button'])[7]"));
	    		    act.moveToElement(MaintenanceReceipt).click().perform();	    		
	     }
	     
	     public void receiptNumber(String SRQid)
	     {
	    	 WebElement TransactionType = driver.findElement(By.xpath("//p-dropdown[@id='48140']"));
		        act.moveToElement(TransactionType).click().perform();
			    	
		    	 WebElement list = driver.findElement(By.xpath("//div[starts-with(@class,'p-dropdown-items-wrapper')]"));
		    	 wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//div[starts-with(@class,'p-dropdown-items-wrapper')]")));

		    	 WebElement selectOption= driver.findElement(By.xpath("//li[@aria-label=' "+SRQid+ " ']"));
				 selectOption.click();
	     }
	     
	     //methods for dispatch
	     
	     public void raiseMaintenanceDispatch()
	     {
	    	 WebElement MaintenanceDispatch = driver.findElement(By.xpath("(//button[@type='button'])[8]"));
	    		    act.moveToElement(MaintenanceDispatch).click().perform();	    		
	     }
	     
	     public void receiptNumberforDispatch(String SRQid)
	     {
	    	 WebElement TransactionType = driver.findElement(By.xpath("//p-dropdown[@id='48165']"));
		        act.moveToElement(TransactionType).click().perform();
			    	
		    	 WebElement list = driver.findElement(By.xpath("//div[starts-with(@class,'p-dropdown-items-wrapper')]"));
		    	 wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//div[starts-with(@class,'p-dropdown-items-wrapper')]")));

		    	 WebElement selectOption= driver.findElement(By.xpath("//li[@aria-label=' "+SRQid+ " ']"));
				 selectOption.click();
	     }
	     public void assetPhoto() 
		    {
		        WebElement Photo1= driver.findElement(By.xpath("//div[@id='48280']"));
		        act.moveToElement(Photo1).click().perform();
		        WebElement takePhoto1 = driver.findElement(By.xpath("//button[@class='p-element p-button-outlined p-button p-component']"));
		        act.moveToElement(takePhoto1).click().perform();
		        WebElement capturePhoto1 = driver.findElement(By.xpath("//button[@label='CAPTURE']"));
		        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//button[@label='CAPTURE']")));

		        act.moveToElement(capturePhoto1).click().perform();
		    }
	     
}

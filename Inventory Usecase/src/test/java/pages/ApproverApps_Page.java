package pages;

import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.FileReader;
import java.util.List;
import java.util.Properties;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ApproverApps_Page 
{
	public static WebDriver driver;
	
	 public static WebDriverWait wait;
	  
	 Actions act= new Actions(driver);
	
	 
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
	     public By approvalDashboard = By.id("pr_id_5-table");
	     public By actionButton= By.xpath("(//button[@type='button'])[12]");
	  	String ISRid;
	  	String PRid;
	  	String STRid;
	  	String MRid;
	  	
	  //Constructor for page class
		public ApproverApps_Page (WebDriver driver)
		{
			ApproverApps_Page.driver= driver;
			ApproverApps_Page.wait= new WebDriverWait(driver, 10);
		}
		
		//methods fro validating page
		 public void validateDashboard()
		   {
			   String title= driver.getCurrentUrl();
			   if (title.contains("dashboard"))
			   {
				   System.out.println("Logged in as Superior");
			   }   
		   }
		//method for clicking dashboards menu
		 
		 public void clickDashboardmenu()
		    {
		    	WebElement Dashboardmenu = driver.findElement(By.xpath("(//span[@class='label-wrapper'])[2]"));
		    	act.moveToElement(Dashboardmenu).click().perform();
		    }
		 
		 //methods for clicking maintenance dashboard
		 
		 public void clickMaintenanceApproval()
		 {
			 WebElement MaintenanceApproval = driver.findElement(By.xpath("(//span[@class='label-wrapper'])[3]"));
			act.moveToElement(MaintenanceApproval).click().perform();
		 }
       
		//methods for approve action from richard for maintenance request
		 public void approveActionForMR() throws Throwable
		 {
			 FileReader fr= new FileReader("./CaptureData/MaintenanceRequestNumber.txt");
		    	BufferedReader br= new BufferedReader(fr);
		    	String MRid= br.readLine();
		    	
		    	WebElement maintenanceRequestDashboard= driver.findElement(By.xpath("//table[@class='p-datatable-table']/tbody"));
		    	List<WebElement> rows= maintenanceRequestDashboard.findElements(By.xpath("//table[@class='p-datatable-table']/tbody/tr"));
	          
		    	for (int i=1; i<rows.size(); i++)
		    	{
		    		List<WebElement> cols= rows.get(i).findElements(By.xpath("//table[@class='p-datatable-table']/tbody/tr/td[7]"));
		    		if(cols.get(1).getText().equals(ISRid))
		    		{
		    			cols.get(7).findElement(actionButton).click();
		    		    WebElement approval =driver.findElement(By.xpath("//span[contains(text(),'Approvals')]"));
		  			    act.moveToElement(approval).click().perform();
	                    wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//span[contains(text(),'Approvals')]")));
		    			
	                    WebElement option = driver.findElement(By.xpath("//div[starts-with(@class,'p-dropdown-items-wrapper')]"));
		    			act.moveToElement(option).click().perform();
		    	    	wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//div[starts-with(@class,'p-dropdown-items-wrapper')]")));
		    	    	
		    	    	WebElement selectOption = driver.findElement(By.xpath("//li[@aria-label='APPROVED']"));
		    	    	selectOption.click();
		    			
		    			WebElement comment=driver.findElement(By.xpath("//textarea[@placeholder='Comments']"));
		    			comment.sendKeys("Approved");
		    			
		    			WebElement okBtn= driver.findElement(By.xpath("//button[contains(.,'OK')]"));
		    			okBtn.click();
		    			break;
		    		}
		    	} 
		 }
		 
		 //methods for approve action from richard of asset request raised by user
		 
		 public void approveActionForISR() throws Throwable
		    {
		    	//read the ISRid from notepad
		    	FileReader fr= new FileReader("./CaptureData/AssetRequestNumber.txt");
		    	BufferedReader br= new BufferedReader(fr);
		    	String ISRid= br.readLine();
		    	
		    	//method for table choosing particular request
		    	WebElement assetDashboard= driver.findElement(By.xpath("//table[@class='p-datatable-table']/tbody"));
		    	List<WebElement> rows= assetDashboard.findElements(By.xpath("//table[@class='p-datatable-table']/tbody/tr"));
		    	
		    	for (int i=1; i<rows.size(); i++)
		    	{
		    		List<WebElement> cols= rows.get(i).findElements(By.xpath("//table[@class='p-datatable-table']/tbody/tr/td[5]"));
		    		if(cols.get(1).getText().equals(ISRid))
		    		{
		    			cols.get(5).findElement(actionButton).click();
		    		    WebElement approval =driver.findElement(By.xpath("//span[contains(text(),'Approvals')]"));
		  			    act.moveToElement(approval).click().perform();
	                    wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//span[contains(text(),'Approvals')]")));
		    			
	                    WebElement option = driver.findElement(By.xpath("//div[starts-with(@class,'p-dropdown-items-wrapper')]"));
		    			act.moveToElement(option).click().perform();
		    	    	wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//div[starts-with(@class,'p-dropdown-items-wrapper')]")));
		    	    	
		    	    	WebElement selectOption = driver.findElement(By.xpath("//li[@aria-label='APPROVED']"));
		    	    	selectOption.click();
		    			
		    			WebElement comment=driver.findElement(By.xpath("//textarea[@placeholder='Comments']"));
		    			comment.sendKeys("Approved");
		    			
		    			WebElement okBtn= driver.findElement(By.xpath("//button[contains(.,'OK')]"));
		    			okBtn.click();
		    			break;
		    		}
		    	}
		    	
		    }
		 // methods for approve action of Purchase request 
		 
		 public void approveActionForPR() throws Throwable
		    {
		    	//read the PRid from notepad
		    	FileReader fr= new FileReader("./CaptureData/PurchaseRequestNumber.txt");
		    	BufferedReader br= new BufferedReader(fr);
		    	PRid= br.readLine();
		    	
		    	//method for table choosing particular request
		    	WebElement purchaseRequestDashboard= driver.findElement(By.xpath("//table[@class='p-datatable-table']/tbody"));   
		    	List<WebElement> rows= purchaseRequestDashboard.findElements(By.xpath("//table[@class='p-datatable-table']/tbody/tr"));
		    	
		    	for (int i=1; i<rows.size(); i++)
		    	{
		    		List<WebElement> cols= rows.get(i).findElements(By.xpath("//table[@class='p-datatable-table']/tbody/tr/td[5]"));
		    		if(cols.get(1).getText().equals(PRid))
		    		{
		    			cols.get(5).findElement(actionButton).click();
		    		    WebElement approval =driver.findElement(By.xpath("//span[contains(text(),'Approvals')]"));
		  			    act.moveToElement(approval).click().perform();
	                    wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//span[contains(text(),'Approvals')]")));
		    			
		    			WebElement option = driver.findElement(By.xpath("//div[starts-with(@class,'p-dropdown-items-wrapper')]"));
		    			act.moveToElement(option).click().perform();
		    	    	wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//div[starts-with(@class,'p-dropdown-items-wrapper')]")));
		    	    	
		    	    	WebElement selectOption = driver.findElement(By.xpath("//li[@aria-label='APPROVED']"));
		    	    	selectOption.click();
		    			
		    			WebElement comment=driver.findElement(By.xpath("//textarea[@placeholder='Comments']"));
		    			comment.sendKeys("Approved");
		    			
		    			WebElement okBtn= driver.findElement(By.xpath("//button[contains(.,'OK')]"));
		    			okBtn.click();
		    			break;
		    		}
		    	}
		    	
		    }
		 
		 // methods for approve action of stock transfer request (2nd dashboard)
		 
		 public void approveActionForSTR () throws Throwable
		 {
		   FileReader fr= new FileReader("./CaptureData/StockTransferRequestNumber.txt");
	 	   BufferedReader br= new BufferedReader(fr);
	 	   STRid= br.readLine(); 
		 
	 	   WebElement TransferRequestDashboard = driver.findElement(By.xpath("//div[contains(text(),'Asset Transfer Requests')]"));
	 	   act.moveToElement(TransferRequestDashboard).click().perform();
	 	   wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//div[contains(text(),'Asset Transfer Requests')]")));
	 	   
	 	   WebElement table = driver.findElement(By.xpath("//table[@class='p-datatable-table']/tbody"));
	 	   List<WebElement> rows = table.findElements(By.xpath("//table[@class='p-datatable-table']/tbody/tr"));
	 	   
	 	  for (int i=1; i<rows.size(); i++)
	  	   {
	  		List<WebElement> cols= rows.get(i).findElements(By.xpath("//table[@class='p-datatable-table']/tbody/tr/td[6]"));
	  		if(cols.get(1).getText().equals(STRid))
	  		{
	  			cols.get(6).findElement(actionButton).click();
	  			WebElement approval =  driver.findElement(By.xpath("//span[contains(text(),'Approvals')]"));
	  			act.moveToElement(approval).click().perform();
	  			
	  			WebElement option = driver.findElement(By.xpath("//div[starts-with(@class,'p-dropdown-items-wrapper')]"));
	  			act.moveToElement(option).click().perform();
	  	    	wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//div[starts-with(@class,'p-dropdown-items-wrapper')]")));
	  	    	
	  	    	WebElement selectOption = driver.findElement(By.xpath("//li[@aria-label='APPROVED']"));
	  	    	selectOption.click();
	  			
	  			WebElement comment=driver.findElement(By.xpath("//textarea[@placeholder='Comments']"));
	  			comment.sendKeys("Approved");
	  			
	  			WebElement okBtn= driver.findElement(By.xpath("//button[contains(.,'OK')]"));
	  			okBtn.click();
	  			break;
	  		}
	  	} 
		 }
		 
		  	
}

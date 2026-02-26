package pages;

import java.awt.Window;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileInputStream;
import java.io.FileReader;
import java.io.FileWriter;
import java.time.Duration;
import java.util.List;
import java.util.Properties;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import pageFactory.driverFactory;
import org.openqa.selenium.JavascriptExecutor;


public class UserApps_Page 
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
	     //By locators
	     
	     String ISRid; 
	     String SRQid;
	     public By actionButton= By.xpath("(//button[@type='button'])[12]");
	     public By addDatabtn= By.xpath("(//button[@type='button'])[7]");
	     public By addBtn= By.xpath("//button[@label='Add']");
	     
	     public By assetNameList= By.xpath("//p-dropdown[@id='47641']");
	
	  // constructor for page class
	   
	     public  UserApps_Page (WebDriver driver)
	     {
	    	 UserApps_Page.driver= driver;
	    	 UserApps_Page.wait = new WebDriverWait(driver, 10);
	     }
	
	     public void launchURL()
	     {
	    	  driver.get(pf.getProperty("url"));	  
	     }
	     
	    

	
	   //Login page validator for users
	     public void loginPageforUser ()
	     {
	     	 String loginPageforUser= driver.getCurrentUrl();
	     	 if(loginPageforUser.contains("menuforms"))
	     	 {
	     		 System.out.println("Logged in as user");
	     	 }
	     } 
	     //method for clicking my assets menu
	     public void selectMyAssets()
	     {
	    	 WebElement myAssets = driver.findElement(By.xpath("(//span[@class='label-wrapper'])[2]"));
	    	 act.moveToElement(myAssets).click().perform();
	     }
	    
	     //Raise asset request by user
	     
	     public void raiseAssetRequest()
	     {
	          WebElement addDataButton= driver.findElement(addDatabtn);
	          
	 			act.moveToElement(addDataButton).click().perform();
	     }
	     public void addBtn() 
	     {
	           WebElement addButton= driver.findElement(addBtn);
	          
	           act.moveToElement(addButton).click().perform();
	           
	     }
	     public void captureISRid() throws Throwable 
	     { 
	     	 ISRid = driver.findElement(By.xpath("//span[contains(text(),'ISR')]")).getText().toString();
	   
	     	//method for capturing asset request number into notepad
	     	FileWriter fw = new FileWriter("./CaptureData/AssetRequestNumber.txt");
	     	
	     	//allocate memory for physical file
	     	BufferedWriter bw = new BufferedWriter(fw);
	     	
	     	bw.write(ISRid);
	     	return;   	
	     }
	     
	     public void assetName(String assetname) throws InterruptedException
	     {
	     	driver.findElement(assetNameList).click();     	
	     	WebElement assetName= driver.findElement(By.xpath("//span[@id='pr_id_8_list' and text()=' "+assetname+" ']"));		
	     	act.moveToElement(assetName).click().perform();
	     }
	     
	     public void requiredQuantity(String quantity)
	     {
	     	driver.findElement(By.xpath("//input[@id='47632']")).sendKeys(quantity);
	     }
	     
	
	
	public void requiredDate(String date)
	{
		WebElement requiredBy= driver.findElement(By.xpath("//input[@placeholder='Required By']"));
		act.moveToElement(requiredBy).click().perform();
		
		 String[] temp= date.split("-");
		 
		String year = temp[0];
		String month= temp[1];   
		String dt= temp[2];                      
		
		 String calyear =driver.findElement(By.className("//button[starts-with(@class,'p-datepicker-year p-link')]")).getText();
		while(!calyear.equals(year))
		{
			driver.findElement(By.xpath("//button[contains(@class,'next p-link')]")).click();
			calyear =driver.findElement(By.className("//button[starts-with(@class,'p-datepicker-year p-link')]")).getText();
		}
		
		String calmonth= driver.findElement(By.xpath("//button[starts-with(@class,'p-datepicker-month p-link')]")).getText();
		while(!calmonth.equals(month))
		{                                
			driver.findElement(By.xpath("//button[contains(@class,'next p-link')]")).click();
			calmonth= driver.findElement(By.xpath("//button[starts-with(@class,'p-datepicker-year p-link')]")).getText();
		}
		WebElement calender= driver.findElement(By.className("//table[starts-with(@class,'p-datepicker-calendar')]"));
        List<WebElement> rows = calender.findElements(By.tagName("tr"));
        for(int i=1 ;i<rows.size();i++)
        {
        	List<WebElement> cols= rows.get(i).findElements(By.tagName("td"));
        	for (WebElement ele: cols)
        	{
        		if(ele.getText().equals(dt))
        		{
        			ele.click();
        			break;
        		}
        	}
        }
	}
		
	 
    
    	
    	//methods for raising maintenance request
    	
	public void raiseMaintenanceRequest()
	{
		WebElement MaintenanceRequest = driver.findElement(By.xpath("(//button[@type='button'])[8]"));
	    act.moveToElement(MaintenanceRequest).click().perform();
	}
	
   	public void captureSRQid() throws Throwable
    	{
    		
    	
    	SRQid = driver.findElement(By.xpath("//div[contains(text(),'SRQ')]")).getText().toString();
   	 
     	//method for capturing asset request number into notepad
     	FileWriter fw = new FileWriter("./CaptureData/MaintenanceRequestNumber.txt");
     	
     	//allocate memory for physical file
     	BufferedWriter bw = new BufferedWriter(fw);
     	
     	bw.write(SRQid);
     	return; 
    	}
    	
   	public void enterRFIDforMR(String RFID)
   	{
   		WebElement RFIDforMR= driver.findElement(By.xpath("//input[@id='48264']"));
   		act.moveToElement(RFIDforMR).sendKeys(RFID).perform();
   	}
    	
   	public void uploadPhoto()
   	{
   		WebElement Photo = driver.findElement(By.xpath("//div[@id='48276']"));
   		act.moveToElement(Photo).click().perform();
        WebElement takePhoto = driver.findElement(By.xpath("//button[@class='p-element p-button-outlined p-button p-component']"));
        act.moveToElement(takePhoto).click().perform();
        WebElement capturePhoto = driver.findElement(By.xpath("//button[@label='CAPTURE']"));
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//button[@label='CAPTURE']")));
        act.moveToElement(capturePhoto).click().perform();
   	}
   	
   	public void assetDescription(String description)
   	{
   	   WebElement Description = driver.findElement(By.xpath("//textarea[@id='48277']"));
   	   Description.sendKeys(description);
   	   
   	}
   	public void maintenanceType(String type)
   	{
   		WebElement TypeofMaintenance = driver.findElement(By.xpath("//p-dropdown[@id='47727']"));
   		act.moveToElement(TypeofMaintenance).click().perform();
    	
   	 WebElement list = driver.findElement(By.xpath("//div[starts-with(@class,'p-dropdown-items-wrapper')]"));
   	 wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//div[starts-with(@class,'p-dropdown-items-wrapper')]")));

   	 WebElement selectOption= driver.findElement(By.xpath("//li[@aria-label=' "+type+ " ']"));
		 selectOption.click();
   	}
   	
   	
   	
	 //methods for acknowledgement receipt
    	
    	public void raiseAckReceipt()
    	{
    		WebElement Ackreceipt= driver.findElement(By.xpath("(//button[@type='button'])[9]"));
    		act.moveToElement(Ackreceipt).click().perform();
    	}
       
    	public void transactionType(String type)
    	{
    		WebElement TransactionType = driver.findElement(By.xpath("//p-dropdown[@id='48200']"));
	        act.moveToElement(TransactionType).click().perform();
		    	
	    	 WebElement list = driver.findElement(By.xpath("//div[starts-with(@class,'p-dropdown-items-wrapper')]"));
	    	 wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//div[starts-with(@class,'p-dropdown-items-wrapper')]")));

	    	 WebElement selectOption= driver.findElement(By.xpath("//li[@aria-label=' "+type+ " ']"));
			 selectOption.click();
    	}
    	
	    public void requestNumber(String requestNo) 
	    {
	    	WebElement AssetNumber = driver.findElement(By.xpath("//p-dropdown[@id='48199']"));
	        act.moveToElement(AssetNumber).click().perform();
		    	
	    	 WebElement list = driver.findElement(By.xpath("//div[starts-with(@class,'p-dropdown-items-wrapper')]"));
	    	 wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//div[starts-with(@class,'p-dropdown-items-wrapper')]")));

	    	 WebElement selectOption= driver.findElement(By.xpath("//li[@aria-label=' "+requestNo+ " ']"));
			 selectOption.click();
	    }
	    public void uploadPhotoafterMaintenance() 
	    {
	        WebElement Photo1= driver.findElement(By.xpath("//div[@id='48259']"));
	        act.moveToElement(Photo1).click().perform();
	        WebElement takePhoto1 = driver.findElement(By.xpath("//button[@class='p-element p-button-outlined p-button p-component']"));
	        act.moveToElement(takePhoto1).click().perform();
	        WebElement capturePhoto1 = driver.findElement(By.xpath("//button[@label='CAPTURE']"));
	        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//button[@label='CAPTURE']")));
	        act.moveToElement(capturePhoto1).click().perform();
	        
	        WebElement Photo2= driver.findElement(By.xpath("//div[@id='48260']"));
	        JavascriptExecutor js = (JavascriptExecutor) driver;
	        js.executeScript("arguments[0].scrollIntoView({ behavior: 'smooth', block: 'nearest', inline: 'start' });", Photo2);

	        act.moveToElement(Photo2).click().perform();
	        WebElement takePhoto2 = driver.findElement(By.xpath("//button[@class='p-element p-button-outlined p-button p-component']"));
	        act.moveToElement(takePhoto2).click().perform();
	        WebElement capturePhoto2 = driver.findElement(By.xpath("//button[@label='CAPTURE']"));
	        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//button[@label='CAPTURE']")));
	        act.moveToElement(capturePhoto2).click().perform();
	        
	    }
	
	
	
	
	
}

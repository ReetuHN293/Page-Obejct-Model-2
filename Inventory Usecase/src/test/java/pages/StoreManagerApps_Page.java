package pages;

import java.io.BufferedWriter;
import java.io.FileInputStream;
import java.io.FileWriter;
import java.io.IOException;
import java.time.Duration;
import java.util.List;
import java.util.Properties;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;


public class StoreManagerApps_Page

{
	
	public static  WebDriver driver;
	 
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
	 
          String  PRid;
          String STRid;
     public  By  addButton1 = By.xpath("(//button[@type='button'])[9]");
     public By addButton2= By.xpath("(//button[@type='button'])[10]");
     public By requestID= By.xpath("//span[contains(text(),'PR')]");
     public By actionButton= By.xpath("//tbody/tr[1]/td[5]/div[1]/div[1]/div[1]/button[1]");
     public By inwardOutward= By.xpath("");
     public By issuance= By.xpath("(//span[@class='p-button-icon pi icon-plus'])[2]");
     public By issuanceDropdown= By.xpath("//div[@role='button']");
     
     
     // Constructor for page class
     public StoreManagerApps_Page (WebDriver driver)
     {
    	StoreManagerApps_Page.driver= driver;
    	StoreManagerApps_Page.wait= new WebDriverWait(driver, 10);
     }
   
    

	public void loginPageforStoreManager()
    {
    	String title= driver.getCurrentUrl();
    	if(title.contains("menuforms"))
    	{
    		System.out.println("Logged in as store manager");
    	}
    }
    
 
    //methods for clicking menus
    public void clickRequestMenu()
    {
    	WebElement Requestmenu = driver.findElement(By.xpath("(//span[@class='label-wrapper'])[2]"));
    	act.moveToElement(Requestmenu).click().perform();
    }
    
    public void clickIOmenu()
    {
    	WebElement IOmenu = driver.findElement(By.xpath("(//span[@class='label-wrapper'])[3]"));
    	act.moveToElement(IOmenu).click().perform();
    }
    
    //methods for raising purchase request
    
    public void raisePurchaseRequest()
	{
	    	 WebElement purchaseRequest = driver.findElement(addButton1);
	    	 act.moveToElement(purchaseRequest).click().perform();
	    	 
	}
    
    
	public void capturePRid() throws Throwable
	{
		PRid = driver.findElement(By.xpath("//span[contains(text(),'PR')]")) .getText().toString();
		FileWriter fw = new FileWriter("./CaptureData/PurchaseRequestNumber.txt");
		BufferedWriter bw = new BufferedWriter(fw);
    	bw.write(PRid);
    	return;
	}
	public void product(String product)
	{
			WebElement productList =  driver.findElement(By.xpath("//p-dropdown[@id='47579']"));
			act.moveToElement(productList).click().perform();
			
			WebElement option = driver.findElement(By.xpath("//div[starts-with(@class,'p-dropdown-items-wrapper')]"));
			act.moveToElement(option).click().perform();
	    	wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//div[starts-with(@class,'p-dropdown-items-wrapper')]")));
	    	
	    	WebElement selectOption = driver.findElement(By.xpath("//li[@aria-label='"+ product+ "']"));
	    	selectOption.click();
			
	}
	
	public void requiredQuantity(String quantity)
	{
	     WebElement Quantity = driver.findElement(By.xpath("//input[@id='47315'] "));
	      act.moveToElement(Quantity).click().perform();
	}
	
	public void requiredBy(String date)
	{
		WebElement requiredBy= driver.findElement(By.xpath("//p-calendar[@id='47316']"));
		act.moveToElement(requiredBy).click().perform();
		
		 String[] temp= date.split("-");
		 
		String year = temp[0];
		String month= temp[1];   
		String dt= temp[2];      
		
		String calyear =driver.findElement(By.xpath("//button[starts-with(@class,'p-datepicker-year p-link')]")).getText();
		while(!calyear.equals(year))
		{                                
			driver.findElement(By.xpath("//button[contains(@class,'next p-link')]")).click();
			calyear =driver.findElement(By.xpath("//button[starts-with(@class,'p-datepicker-year p-link')]")).getText();
		}
		
		String calmonth= driver.findElement(By.xpath("//button[starts-with(@class,'p-datepicker-month p-link')]")).getText();
		while(!calmonth.equals(month))
		{                                     
			driver.findElement(By.xpath("//button[contains(@class,'next p-link')]")).click();
			calmonth= driver.findElement(By.xpath("//button[starts-with(@class,'p-datepicker-month p-link')]")).getText();
		}
		WebElement calender= driver.findElement(By.xpath("//table[starts-with(@class,'p-datepicker-calendar')]"));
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
        	
	// methods for raising stock transfer request
	
	public void raiseStockTransferRequest()
	{
		WebElement raiseRequest=driver.findElement(addButton2);
		raiseRequest.click();
	}
	
	public void captureSTRid() throws Throwable
	{
		STRid = driver.findElement(By.xpath("//span[contains(text(),'STR')]")).getText().toString();
    	 
     	//method for capturing asset request number into notepad
     	FileWriter fw = new FileWriter("./CaptureData/StockTransferRequestNumber.txt");
     	
     	//allocate memory for physical file
     	BufferedWriter bw = new BufferedWriter(fw);
     	
     	bw.write(STRid);
     	return; 
	}
	
		public void productName(String product)
		{
				WebElement productList =  driver.findElement(By.xpath("//p-dropdown[@id='47586']"));
				act.moveToElement(productList).click().perform();
				
				WebElement option = driver.findElement(By.xpath("//div[starts-with(@class,'p-dropdown-items-wrapper')]"));
				act.moveToElement(option).click().perform();
		    	wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//div[starts-with(@class,'p-dropdown-items-wrapper')]")));
		    	
		    	WebElement selectOption = driver.findElement(By.xpath("//li[@aria-label='"+ product+ "']"));
		    	selectOption.click();
		}
	   
		public void quantityRequired(String quantity)
	    {
		        WebElement Quantity = driver.findElement(By.xpath("//input[@id='47485']"));
		        Quantity.sendKeys(quantity);
	    }
		
		// date format yyyy-mm-dd
		
		public void requiredDate(String date)
		{
			WebElement requiredBy = driver.findElement(By.xpath("//p-calendar[@id='47486']"));
			act.moveToElement(requiredBy).click().perform();
			
			 String[] temp= date.split("-");
			 
			String year = temp[0];
			String month= temp[1];   
			String dt= temp[2];      
			
			 String calyear =driver.findElement(By.xpath("//button[starts-with(@class,'p-datepicker-month p-link')]")).getText();
			while(!calyear.equals(year))
			{                                
				driver.findElement(By.xpath("//button[contains(@class,'next p-link')]")).click();
				calyear =driver.findElement(By.xpath("//button[starts-with(@class,'p-datepicker-month p-link')]")).getText();
			}
			
			String calmonth= driver.findElement(By.xpath("//button[starts-with(@class,'p-datepicker-year p-link')]")).getText();
			while(!calmonth.equals(month))
			{                                     
				driver.findElement(By.xpath("//button[contains(@class,'next p-link')]")).click();
				calmonth= driver.findElement(By.xpath("//button[starts-with(@class,'p-datepicker-year p-link')]")).getText();
			}
			WebElement calender= driver.findElement(By.xpath("//table[starts-with(@class,'p-datepicker-calendar')]"));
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
		
    
    // methods for raising receipt by store manager
    
    public void receipt()
    {
    	 WebElement receipt = driver.findElement(addButton1);
    	 act.moveToElement(receipt).click().perform();
    }
    public void  typeOfReceipt(String receipttype)
    {
    	WebElement receiptType= driver.findElement(By.xpath("//p-dropdown[@id='47389']"));
    	act.moveToElement(receiptType).click().perform();  
    	
    	WebElement option = driver.findElement(By.xpath("//div[starts-with(@class,'p-dropdown-items-wrapper')]"));
		act.moveToElement(option).click().perform();
    	wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//div[starts-with(@class,'p-dropdown-items-wrapper')]")));
    	
    	WebElement selectOption = driver.findElement(By.xpath("//li[@aria-label='"+ receipttype+ "']"));
    	selectOption.click();
    }
    public void chooseRequestID(String ID)
    {
    	WebElement requestID = driver.findElement(By.xpath("//p-dropdown[@id='47390']"));
    	act.moveToElement(requestID).click().perform();  
        
    	WebElement option = driver.findElement(By.xpath("//div[starts-with(@class,'p-dropdown-items-wrapper')]"));
		act.moveToElement(option).click().perform();
    	wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//div[starts-with(@class,'p-dropdown-items-wrapper')]")));
    	
    	WebElement selectOption = driver.findElement(By.xpath("//li[@aria-label='"+ ID+ "']"));
    	selectOption.click();
    	
    }
    public void quantityReceived(String Quantity)
    {
    	WebElement quantity = driver.findElement(By.xpath("//input[@id='47456']"));
    	quantity.sendKeys(Quantity);
    }
   
  // methods for issuance for store manager
    
	public void selectIssuance()
	{
		WebElement clickIssuance = driver.findElement(addButton2);
		clickIssuance.click();
	}
	
	public void typeofIssuance(String issuancetype)
	{
		WebElement issuanceType= driver.findElement(By.xpath("//p-dropdown[@id='47606']"));	   
	    act.moveToElement(issuanceType).click().perform();
	    
	    WebElement option = driver.findElement(By.xpath("//div[starts-with(@class,'p-dropdown-items-wrapper')]"));
		act.moveToElement(option).click().perform();
    	wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//div[starts-with(@class,'p-dropdown-items-wrapper')]")));
    	
    	WebElement selectOption = driver.findElement(By.xpath("//li[@aria-label='"+issuancetype+ "']"));
    	selectOption.click();
    	
	}     
	public void issuanceRequestID(String ID) throws Throwable
	{
    	WebElement orderNumber= driver.findElement(By.xpath("//p-dropdown[@id='47610']"));
    	act.moveToElement(orderNumber).click().perform();
    	
    	WebElement option = driver.findElement(By.xpath("//div[starts-with(@class,'p-dropdown-items-wrapper')]"));
		act.moveToElement(option).click().perform();
    	wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//div[starts-with(@class,'p-dropdown-items-wrapper')]")));
    	
    	WebElement selectOption = driver.findElement(By.xpath("//li[@aria-label='"+ID+ "']"));
    	selectOption.click();
    	}
	
	 
	public void dispatchQuantity(String quantity)
	{
		WebElement dispatch = driver.findElement(By.xpath("//input[@id='47697']"));
		dispatch.sendKeys(quantity);
	}   
	
	
      	
	
	
	
}











 
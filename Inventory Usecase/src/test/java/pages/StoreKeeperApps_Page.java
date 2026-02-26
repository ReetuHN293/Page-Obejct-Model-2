package pages;

import java.io.BufferedWriter;
import java.io.FileInputStream;
import java.io.FileWriter;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import javax.swing.text.html.HTMLDocument.HTMLReader.HiddenAction;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import pageFactory.driverFactory;

public class StoreKeeperApps_Page 

{
	
	public  static WebDriver driver;
	
	 public static WebDriverWait wait;
	
	  Actions act= new Actions(driver);
	
	//constructor for page class
	  
	  public  StoreKeeperApps_Page (WebDriver driver)
	     {
	    	StoreKeeperApps_Page.driver= driver;
	    	StoreKeeperApps_Page.wait= new WebDriverWait(driver, 10);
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
	     //By locators
	     
	     public By addBtn= By.xpath("//button[@label='Add']");
         String PRid;
	     String ISRid;
	     String UPC;
	     
	     
	     //methods
	     
	     public void loginPageforStorekeeper()
	    	 {
	    	    	String title= driver.getCurrentUrl();
	    	    	if(title.contains("application"))
	    	    	{
	    	    		System.out.println("Logged in as store keeper");
	    	    	}
	    	    }
	     
	     //methods to choose asset onboarding menu
	     
	     public void onboardingMenu()
	     {
	    	 WebElement Onboardingmenu = driver.findElement(By.xpath("(//span[@class='label-wrapper'])[2]"));
	    	act.moveToElement(Onboardingmenu).click().perform(); 
	     }
	     
	     
	     //methods for asset onboarding apps
	     
	     public void chooseReceiptNumber()
	     {
	    	 WebElement receipt = driver.findElement(By.xpath("//p-dropdown[@id='47807']"));
	    	 act.moveToElement(receipt).click().perform();
	    	 
	    	 WebElement list = driver.findElement(By.xpath("//div[starts-with(@class,'p-dropdown-items-wrapper')]"));
		    wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//div[starts-with(@class,'p-dropdown-items-wrapper')]")));
		    
		    WebElement selectOption= driver.findElement(By.xpath("//li[contains(@aria-label,'IN')]"));
		    selectOption.click();  
	     }
	  
	     public void product(String Product)
	     {
	    	 WebElement product = driver.findElement(By.xpath("//p-dropdown[@id='47911']"));
	    	 act.moveToElement(product).click().perform();
	    	 
	    	 WebElement list = driver.findElement(By.xpath("//div[starts-with(@class,'p-dropdown-items-wrapper')]"));
	    	 wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//div[starts-with(@class,'p-dropdown-items-wrapper')]")));

	    	 WebElement selectOption= driver.findElement(By.xpath("//li[@aria-label=' "+ Product + " ']"));
			 selectOption.click(); 
	     }
	     
	     public void enterRFID (String RFID)
	     {
	    	 WebElement RFid = driver.findElement(By.xpath("//input[@id='47782']"));
	    	 RFid.sendKeys(RFID);
	     }
         
	     public void serialNo(String SerialNo)
	     {
	    	 WebElement SerialNumber = driver.findElement(By.xpath("//input[@id='47884']"));
	    	 SerialNumber.sendKeys(SerialNo);
	     }
	     public void aisle (String Aisle)
	     {
	    	 WebElement aisleValue = driver.findElement(By.xpath("//input[@id='47918']"));
	    	 aisleValue.sendKeys(Aisle);
	     }
	     public void shelf (String Shelf)
	     {
	    	 WebElement shelfNumber = driver.findElement(By.xpath("//input[@id='47919']"));
	    	 shelfNumber.sendKeys(Shelf);
	     }
	     public void captureUPCforPR() throws Throwable
	     {
	    	 UPC = driver.findElement(By.xpath("//span[contains(text(),'UPC')]")).getText().toString();
		  	   
		     	//method for capturing asset request number into notepad
		     	FileWriter fw = new FileWriter("./CaptureData/PurchaseRequestNumber/UPC.txt");
		     	
		     	//allocate memory for physical file
		     	BufferedWriter bw = new BufferedWriter(fw);
		     	
		     	bw.write(UPC);
		     	return; 
	     }
	     
	     //clicking asset management menu
	     
	     public void assetManagement()
	     {
	    	 WebElement Assetmanagement = driver.findElement(By.xpath("//span[normalize-space()='Asset Management']"));
	    	 Assetmanagement.click();
	     }
	     
	     // methods for raising asset receipt by store keeper
	     
	     public void raiseAssetReceipt()
	     {
	    	 WebElement Receipt = driver.findElement(By.xpath("(//button[@type='button'])[8]"));
	    	 Receipt.click();
	     }
	     public void purchaseNumber(String PRid) 
	     {
	    	WebElement purchaseNo = driver.findElement(By.xpath("//p-dropdown[@id='47991']"));
	    	act.moveToElement(purchaseNo).click().perform();
	    	
	    	 WebElement list = driver.findElement(By.xpath("//div[starts-with(@class,'p-dropdown-items-wrapper')]"));
	    	 wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//div[starts-with(@class,'p-dropdown-items-wrapper')]")));

	    	 WebElement selectOption= driver.findElement(By.xpath("//li[@aria-label=' "+ PRid + " ']"));
			 selectOption.click(); 
	     }
	      
	     
	     
	     
	     
	     
	     
	     
	     
	     
	     
	     
	     
	     
	     //methods for raising asset disptach by store keeper
	     
	     public void raiseAssetDispatch()
	     {
	    	 WebElement Dispatch = driver.findElement(By.xpath("(//button[@type='button'])[9]"));
	    	 Dispatch.click();
	     }
	     
	     public void selectTypeofDisptach(String TypeofDispatch) 
	     {
	    	WebElement typeofDispatch= driver.findElement(By.xpath("//p-dropdown[@id='47955']"));
	    	act.moveToElement(typeofDispatch).click().perform();
	    	
	    	 WebElement list = driver.findElement(By.xpath("//div[starts-with(@class,'p-dropdown-items-wrapper')]"));
	    	 wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//div[starts-with(@class,'p-dropdown-items-wrapper')]")));

	    	 WebElement selectOption= driver.findElement(By.xpath("//li[@aria-label=' "+TypeofDispatch  + " ']"));
			 selectOption.click();
	     }
	     
	     public void issuanceReceipt(String ISRid)
	     {
	    	 WebElement IssuanceNumber= driver.findElement(By.xpath("//p-dropdown[@id='47929']"));
		    	act.moveToElement(IssuanceNumber).click().perform();
		    	
		    	 WebElement list = driver.findElement(By.xpath("//div[starts-with(@class,'p-dropdown-items-wrapper')]"));
		    	 wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//div[starts-with(@class,'p-dropdown-items-wrapper')]")));

		    	 WebElement selectOption= driver.findElement(By.xpath("//li[@aria-label=' "+ISRid+ " ']"));
				 selectOption.click();
	     }
	     
	     public void selectProduct(String product)
	     {
	    	 WebElement SelectProduct = driver.findElement(By.xpath("//p-dropdown[@id='47936']"));
	        act.moveToElement(SelectProduct).click().perform();
		    	
	    	 WebElement list = driver.findElement(By.xpath("//div[starts-with(@class,'p-dropdown-items-wrapper')]"));
	    	 wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//div[starts-with(@class,'p-dropdown-items-wrapper')]")));

	    	 WebElement selectOption= driver.findElement(By.xpath("//li[@aria-label=' "+product+ " ']"));
			 selectOption.click();
	     }
	     
	     public void addButton() 
	     {
	    	WebElement Add= driver.findElement(addBtn);
	    	act.moveToElement(Add).click().perform();
	     }
	     
	     public void captureUPCforAR() throws Throwable
	     {
	    	 UPC = driver.findElement(By.xpath("//span[contains(text(),'UPC')]")).getText().toString();
	  	   
		     	//method for capturing asset request number into notepad
		     	FileWriter fw = new FileWriter("./CaptureData/AssetRequestNumber/UPC.txt");
		     	
		     	//allocate memory for physical file
		     	BufferedWriter bw = new BufferedWriter(fw);
		     	
		     	bw.write(UPC);
		     	return;   	
	     }
	     public void enterRFIDforDispatch(String RFID)
	     {
	    	 WebElement RFid = driver.findElement(By.xpath("//input[@id='47941']"));
	    	 RFid.sendKeys(RFID);
	     }
	     public void enterSerialNo(String SerialNo)
	     {
	    	 WebElement SerialNumber= driver.findElement(By.xpath("//input[@id='47948']"));
	    	 SerialNumber.sendKeys(SerialNo);
	    	
	     }
	     
	     
	     
}

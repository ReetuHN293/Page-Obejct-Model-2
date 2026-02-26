package stepDefinitions;

import org.openqa.selenium.WebDriver;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import page_Factory.driverFactory;
import pages.ApproverApps_Page;
import pages.CommonFunctions_Page;
import pages.StoreKeeperApps_Page;
import pages.StoreManagerApps_Page;
import pages.UserApps_Page;

public class AssetRequest_steps 

{
	
	WebDriver driver;
	CommonFunctions_Page CF = new CommonFunctions_Page(driver);
	StoreManagerApps_Page SM = new StoreManagerApps_Page(driver);
	ApproverApps_Page AP = new ApproverApps_Page(driver) ;
	StoreKeeperApps_Page SK = new StoreKeeperApps_Page(driver) ;
	UserApps_Page UA = new UserApps_Page(driver);
	String ISRid;
	String product = ".380 ACP Rounds";
	String RFID = "0015050070";
	String SerialNo= "0015050070";
	String quantity = "1";
	String transactionType = "Asset request";

 
 
 @Given("I have launched {string} for Appsteer portal page")
 public void launchApp(String url)
 {
	 CF.launchApp(url);
 }
 
 //login as user
 @When ("I enter {string} and {string} and click login as user")
 public void loginForUser(String username, String password)
 {
	   CF.loginFucntion("usain@appsteer.io", "admin@2024");
 }
 
 @Then ("I should be logged in as user")
 public void validateUserpage()
 {
	   UA.loginPageforUser();
 }
 @Given ("I navigate to click arrow button")
 public void clickArrow()
 {
	   CF.clickArrowBtn();
 }
 @When ("I click my assets menu")
 public void myAssets()
 {
	   UA.selectMyAssets();
 }
 @When ("I click on asset request add data button")
 public void addData_button()
 {
	   UA.raiseAssetRequest();
 }
 @Given ("I capture the request number of the asset request")
 public void captureID() throws Throwable
 {
	   UA.captureISRid();
 }
 @When ("I click add data button")
 public void addData()
 {
	   UA.addBtn();
 }
 @And ("I enter {string} name of asset")
 public void assetName() throws Throwable
 {
	   UA.assetName(product);
 }
 @And ("I enter {string} quantity required")
 public void requiredQuantity() throws Throwable
 {
	   UA.requiredQuantity(quantity);
 }
 @And ("I enter {string} required by date")
 public void requiredBy() throws Throwable
 {
	   UA.requiredDate("30-11-2024");
 }
 @When ("I click submit button for others")
 public void submit()
 {
	   CF.submitForOthers();
 }
 @And ("I click logout button")
 public void logout()
 {
	   CF.logoutFunction();
 }
 
 //login as approver
 @When ("I enter {string} and {string} and click login as approver") 
 public void loginforSuperior(String username, String password)
 {
	   CF.loginFucntion("richard@appsteer.io", "admin@2024");
 }
@Then ("I should be logged in as approver")
public void validateDashboard()
{
	  AP.validateDashboard();
}
@ When("I approve the particular ISRid request")
public void approveRequest() throws Throwable
{
	 AP.approveActionForISR();
}
@When ("I click submit button for approver")
public void submitApproval()
{
	 CF.submitForApprover();
}

//login as store manager
@When ("I enter {string} and {string} and click login as store manager")
public void loginforStoreManager(String username, String password)
{
	 CF.loginFucntion("stiora@appsteer.io", "admin@2024");
}
@Then ("I should be logged in as store manager")
public void validatePage()
{
	 SM.loginPageforStoreManager();
}
@When ("I click on arrow button")
public void arrowAction()
{
	 CF.clickArrowBtn();
}
@And  ("I click on inwardoutward menu")
public void inwardOutward()
{
	SM.clickIOmenu();
}
@And ("I click to issuance add data")
public void issuance()
{
	SM.selectIssuance();
}
@And("I enter {string} issuance type")
public void issuanceType(String issuancetype) throws Throwable
{
	SM.typeofIssuance("Issuance");
}
@And ("I enter {string} order number")
public void issuanceOrder() throws Throwable
{
	SM.issuanceRequestID(ISRid);
}
@And("I enter {string} dispatch quantity")
public void dispatchQuantity()
{
	SM.dispatchQuantity(quantity);
}

//login as store keeper
@When ("I enter {string} and {string} and click login as store keeper")
public void loginForStoreKeeper()
{
	CF.loginFucntion("stuart@appsteer.io", "admin@2024");
}
@Then ("I should be logged in as store keeper")
public void validatePageforStorekeeper()
{
	SK.loginPageforStorekeeper();
}
@When ("I click asset management menu")
public void assetManagement()
{
	SK.assetManagement();
}
@And ("I click on asset dispatch add button")
public void assetDisptach()
{
	SK.raiseAssetDispatch();
}
@And ("I enter {string} dispatch type")
public void disptachType()
{
	SK.selectTypeofDisptach(transactionType);
}
@And ("I enter {string} issuance receipt number")
public void issuanceReceipt()
{
	SK.issuanceReceipt(ISRid);
}
@And ("I click {string} product")
public void selectProduct()
{
	SK.selectProduct(product);
}
@And ("I capture UPC")
public void captureUPC() throws Throwable
{
	SK.captureUPCforAR();
}
@And ("I enter {string} RFID")
public void enterRFID()
{
	SK.enterRFIDforDispatch(RFID);
}

@And("I enter {string} serial number")
public void enterSerialNumber()
{
	SK.enterSerialNo(SerialNo);
}
//login as user
@When ("I click on my assets menu")
public void clickMyAssets()
{
	UA.selectMyAssets();
}
@And ("I click on acknowledge receipt add button")
public void acknowledge() 
{
	UA.raiseAckReceipt();
}
@When ("I enter {string} transaction type")
public void transactionType() 
{
	UA.transactionType(transactionType);
}
@And ("I enter {string} asset request number")
public void assetNumber()
{
	UA.requestNumber(ISRid);
}
@And("I click upload asset pictures")
public void pictureUpload()
{
	UA.uploadPhoto();
}
	 }
 

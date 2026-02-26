#Author: reetu.hn@isteer.com

@AssetRequest
Feature: Raising an Asset request by user(Usain)

 
@tag1
Scenario: Raising asset request by user (Usain)

    Given I have launched "url" for Appsteer portal page
    When I enter "username" and "password" and click login as user
    Then I should be logged in as user
   
    Given I navigate to click arrow button
    When I click my assets menu
    When I click on asset request add data button
    Given I capture the request number of the asset request
    When I click add data button
    And I enter "Asset name" name of asset
    And I enter "required quantity" quantity required
    And I enter "required date" required by date
    
    When I click submit button for others
    And I click logout button
    
@tag2
Scenario: Asset request approved by approver (Richard)

    When I enter "username" and "password" and click login as approver
    Then I should be logged in as approver
     
    When I approve the particular ISRid request
   
    When I click submit button for approver
    And I click logout button    
    
@tag3    
Scenario: Asset Issuance raised by store manager (Stiora)
   
    When I enter "username" and "password" and click login as store manager
    Then I should be logged in as store manager
    
    When I click on arrow button 
    And  I click on inwardoutward menu
    And I click to issuance add data
    And I enter "Type of issuance" issuance type
    And I enter "Issuance orders" order number
    And I enter "dispatched quantity" dispatch quantity
    
    When I click submit button for others
    And I click logout button
    
@tag4   
Scenario: Asset dispatch done by store keeper(Stuart)
 
    When I enter "username" and "password" and click login as store keeper
    Then I should be logged in as store keeper
    
    When I click asset management menu
    And I click on asset dispatch add button
    And I enter "Type of dispatch" dispatch type
    And I enter "issuance receipt number" issuance receipt number
    And I click "product" product 
    And I capture UPC
    And I enter "RFID" RFID
    And I enter "serial no" serial number
    
    When I click submit button for others
    And I click logout button  
    
@tag5
Scenario: Asset request acknowledge receipt by user

   When I enter "username" and "password" and click login as user
   Then I should be logged in as user
  
  When I click on my assets menu
  And I click on acknowledge receipt add button
  When I enter "transaction type" transaction type 
  And I enter "asset request number" asset request number
  And  I click upload asset pictures 

  When I click submit button for others
  And I click logout button  
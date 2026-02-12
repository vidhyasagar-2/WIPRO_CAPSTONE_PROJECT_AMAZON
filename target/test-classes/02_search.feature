Feature:Validate Search Product Feature
Scenario: Search for a product using valid keyword
    Given Launch Amazon application  search
    When Search for valid <product> 
    Then Verify search results displayed
    
Scenario: Search for a product using invalid keyword
    Given Launch Amazon application  search
    When Search for invalid <product> 
    Then Verify search results not displayed
    
Scenario: Search for a product using special characters
    Given Launch Amazon application  search
    When Search for  <product> with special characters
    Then Verify search results not displayed for special
    
Scenario: Verify search results page is displayed
    Given Launch Amazon application  search
    When Search for <product> to display
    Then Verify search results  page is displayed
    
    
Scenario: Verify products are listed based on search keyword
    Given Launch Amazon application  search
    When Search for <product> to verify
    Then  Verify products are listed based on search keyword
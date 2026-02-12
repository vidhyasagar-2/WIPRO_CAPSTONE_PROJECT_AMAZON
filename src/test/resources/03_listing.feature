Feature:Validate Product Listing Module
Scenario: Verify product listing page displays multiple products
  Given Launch Amazon application  listing
    When Search for <products> 
    Then Verify search result  page is displayed

Scenario:Apply price filter and verify filtered results
  Given Launch Amazon application  listing
    When Search for <products> 
    And  Apply price filter low to high
    Then Verify search results displayed as filtered
   
Scenario: Apply brand filter and verify filtered results
  Given Launch Amazon application  listing
    When Search for <products> 
    And  Apply product filter low to high
    Then Verify search products displayed as filtered 

Scenario: Clear applied filters and verify results reset
  Given Launch Amazon application  listing
    When Search for <products> 
    And  Apply product filter low to high
    And Remove Applied filter
    Then Verify search products displayed are reset
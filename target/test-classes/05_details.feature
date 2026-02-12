Feature:Product Details Module
Scenario:Navigate to product details page
  Given Launch Amazon app
    When Search for a <product> 
    Then Verify Product details page

Scenario:Verify product title is displayed
  Given Launch Amazon app
    When Search for a <product> 
    Then Verify product title is displayed
       
Scenario:Verify product price is displayed
  Given Launch Amazon app
    When Search for a <product> 
    Then Verify product price is displayed
     
Scenario:Verify product images are displayed
  Given Launch Amazon app
When Search for a <product> 
Then Verify product images are displayed

Scenario:Verify product description section is visible
  Given Launch Amazon app
When Search for a <product> 
Then Verify product description section is visible
       
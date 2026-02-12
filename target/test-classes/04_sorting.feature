Feature:Validate Sorting Module
Scenario:Sort products by Price: Low to High
  Given Launch Amazon application sort  listing
    When Click on Sort By Button
    And Click on price low to high
    Then Verify search result  page are displayed

Scenario:Sort products by Customer Review
  Given Launch Amazon application sort  listing
     When Click on Sort By button2 
     And Click on Average Customer Review
     Then Verify search result displayed as filtered
   
Scenario:Verify sorting reflects correctly in product list
  Given Launch Amazon application sort  listing
     When Click on Sort By Button1
     And Click on Average Customer Review and LowToHigh
     Then Verify search Results displayed as filtered 


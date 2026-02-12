Feature:Cart Module
Scenario:Add product to cart
  Given Launch Amazon application cart
    When Search for a <product> to add to cart
    Then Verify Add product to cart

Scenario:Verify product added to cart successfully
  Given Launch Amazon application cart
    When Search for a <product> to add to cart 
    Then Verify product added to cart successfully
       
Scenario:Verify  Remove product from cart
  Given Launch Amazon application cart
    When click remove product from cart
    Then Verify  Remove product from cart
     
Scenario:Verify Verify cart is empty after removald
  Given Launch Amazon application cart
When  click remove product from cart
Then Verify Verify cart is empty after removal


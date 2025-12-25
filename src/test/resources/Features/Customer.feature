Feature: Customer
Scenario: Add new customer
  Given Launch the browser
  When User open the url "https://admin-demo.nopcommerce.com/login"
  Then User enter Email as "admin@yourstore.com" and Password as "admin"
  And Click on login button
  Then User can view Dashboard
  Then User click on Customers menu 
  And User click on Customer
  And User click on Add customer button
  Then User can view Add a new customer page
  When Add user info
  Then save user info
  And user can see confirmation message "The new customer has been added successfully"
  And close the browser

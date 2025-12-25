Feature: LogIn

Scenario: Successful Login with valid credential
  Given Launch the browser
  When User open the url "https://admin-demo.nopcommerce.com/login"
  Then User enter Email as "admin@yourstore.com" and Password as "admin"
  And Click on login button
  Then page title should be "Dashboard / nopCommerce administration"
  Then click on logout button
  Then page title should be "nopCommerce demo store. Login"
  And close the browser

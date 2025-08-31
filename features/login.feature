Feature: Login Module

@validLogin
Scenario: Login with valid mobile number 
Given user opens BookMyShow website
When user clicks on sign in button
And enters valid mobile number
Then user should be directed to the OTP verification page

@invalidLogin
Scenario: Attempt login with invalid movile number
Given user opens BookMyShow website
When user clicks on sign in button
And enters invalid mobile number
Then error message should be displayed


@uiTest
Scenario: Verify login UI elements are functional
Given user opens BookMyShow website
When user clicks on sign in button
Then login UI elements should be visible


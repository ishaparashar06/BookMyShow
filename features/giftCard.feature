Feature: Gift Card Module

Scenario: Validate error message after giving wrong voucher code
  Given user opens BookMyShow website
  When user navigates to Gift Cards section
  Then check gift card balance link should be visible
  When clicks on check gift card balance link
  And enters an invalid voucher code and clicks on check balance
  Then an error message should be displayed
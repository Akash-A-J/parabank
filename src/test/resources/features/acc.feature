Feature: open the new accout after the login
Background:
Given the site need to be loaded
When  i enter the "akash" and the "akash"
And click the login button
Then redirected to homepage "success"
Scenario: open a new savings account 
When i click the open new account 
And click on the savings 
And click open new account 
Then the account need to open 
Feature: The user need to login to with username and password
Background:
Given the site need to be loaded 
Scenario Outline:
When  i enter the "<username>" and the "<password>"
And click the login button
Then redirected to homepage "<result>"
Examples:
| username | password  	| result  |
|  akash   | akash      | success |
|  akash   | password 	| failure |

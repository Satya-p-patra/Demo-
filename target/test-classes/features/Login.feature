Feature: Login Feature
	User should only be able to login with valid credentials
	
	Scenario: Login with valid credentials
	Given User has navigated to the login page
	When User enters valid username
	And User enters valid password
	And User checks remember me checkbox
	And User clicks on login button
	Then user should be able to login
		
	#Scenario: Login with valid username & invalid password
	#Given User has navigated to the login page
	#When User enters valid username
	#And User enters invalid password
	#And User checks remember me checkbox
	#And User clicks on login button
	#Then User shouldn't be able to login 
	
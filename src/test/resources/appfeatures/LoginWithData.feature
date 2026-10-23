Feature: Login with data
Scenario: Login with feature file credentials
Given user is at login page
When user enters username as "testusername"
And user enters password as "Test@1234"
And user clicks on login 2 button with size 4.2 pixel
Then user should be logged in
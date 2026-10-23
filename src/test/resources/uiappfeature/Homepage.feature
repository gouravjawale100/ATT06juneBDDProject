Feature: Homepage functionality
Background:
Given user is at landing page

@smoke
Scenario: verify title of page
Then page title should should contains "Online Shopping"

@regression
Scenario: verify cart icon is displaying
Then cart icon should get displayed

@functional
Scenario: checkout the deal section
When user clicks on kids deal
Then user should redirect to kids deal page
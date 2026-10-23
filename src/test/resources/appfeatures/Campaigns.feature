@campaigns
Feature: sending email campaigns
@sanity
Scenario: create campaign
Given user should be at campaigns page
When user click on create campaign button
And user enters information
Then campaign should get

@functional @regression
Scenario: schedule campaign
Given user should be at campaigns page
When user clicks on schedule campaign
And user enters the schedule time
Then campaign should get scheduled

@regression
Scenario: validate sent campaign
Given user should be at campaigns page
When user click on sent count
Then user should see the count of email triggered
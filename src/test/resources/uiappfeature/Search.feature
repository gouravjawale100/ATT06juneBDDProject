Feature: Search functionality
@sanity
Scenario: search mobile through home page
Given user is at landing page
When user search the "mobile" in the text field
Then mobile search results should displayed
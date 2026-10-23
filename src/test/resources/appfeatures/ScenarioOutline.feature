Feature: Signup functionality
Scenario Outline: signup to the application
Given user is at signup page
When user enters name as "<name>" on the form
And user select gender as "<gender>"
And user select the slotnumber <slotnumber>
Then user gets created
And user see creation status as "<status>"

Examples:
| name | gender | slotnumber | status |
| Eder | Male | 1 | true |
| Ron | Male | 2 | false |
| Diana | Female | 3 | true |
| Alex | Male | 4 | true |
Feature: Placing order validation
Scenario: Order confirmation post to product addition
Given I should be at product page
When I click on add to cart button
Then Product should get added to cart
When I click on place order button
Then Order should get placed

Scenario: Validate confirmation message of order
Given product is already added to cart
When I place the order
Then order confirmation message should display
package steps;

import java.time.Instant;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class AddToCartSteps {
	
	String productId;
	
	static Instant timeValue;
	@Given("I should be at product page")
	public void i_should_be_at_product_page() {
	   System.out.println("Nav to product page");
	}
	@When("I click on add to cart button")
	public void i_click_on_add_to_cart_button() {
	   System.out.println("Add button clicked");
	    productId = "ksjahdskhd213e4kwekdw";
	   
	     timeValue = Instant.now();
	}
	@Then("Product should get added to cart")
	public void product_should_get_added_to_cart() {
	   System.out.println("Product addition");
	}
	
	public String getProductId()
	{
		return productId;
	}
	
	
	@Given("product is already added to cart")
	public void product_is_already_added_to_cart() {
	    System.out.println("Given for 2nd scenario");
	}
	@When("I place the order")
	public void i_place_the_order() {
	   System.out.println("order placing...");
	}
	@Then("order confirmation message should display")
	public void order_confirmation_message_should_display() {
	   System.out.println("Confirmation message validated with productId "+productId);
	
	System.out.println("Value of time :"+timeValue);
	}
	

}

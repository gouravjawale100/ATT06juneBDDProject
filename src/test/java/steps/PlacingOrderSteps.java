package steps;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class PlacingOrderSteps {
	
	AddToCartSteps atc;
	public PlacingOrderSteps(AddToCartSteps atc)
	{
		this.atc = atc;
	}
	
	@When("I click on place order button")
	public void i_click_on_place_order_button() {
	    System.out.println("Clicked on place order");
	    
	    
	    System.out.println("product id value is : "+atc.getProductId());
	}
	@Then("Order should get placed")
	public void order_should_get_placed() {
	    System.out.println("Order placed sucessfully");
	    
	}

}

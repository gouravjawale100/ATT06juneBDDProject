package steps;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class ScenarioOutlineSteps {
	
	@Given("user is at signup page")
	public void user_is_at_signup_page() {
	  System.out.println("arrived at signup page");
	}
	@When("user enters name as {string} on the form")
	public void user_enters_name_as_on_the_form(String name) {
	   System.out.println("Entered name as : "+name );
	}
	@When("user select gender as {string}")
	public void user_select_gender_as(String genderValue) {
	  System.out.println("Selected gender is : "+genderValue);
	}
	@When("user select the slotnumber {int}")
	public void user_select_the_slotnumber(Integer int1) {
	    System.out.println("selected slot number is : "+int1);
	}
	@Then("user gets created")
	public void user_gets_created() {
	    System.out.println("user creation validated!!");
	}
	
	@Then("user see creation status as {string}")
	public void user_see_creation_status_as(String stsValue) {
	  
	boolean valueInBoolean = Boolean.parseBoolean(stsValue);
		
		if(valueInBoolean)
		{
			System.out.println("Status received :"+valueInBoolean);
		}
		else {
			System.out.println("Status received : "+ valueInBoolean);
		}
	}


}

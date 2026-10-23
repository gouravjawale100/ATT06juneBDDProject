package steps;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class CampaignsSteps {
	
	@Given("user should be at campaigns page")
	public void user_should_be_at_campaigns_page() {
	  System.out.println("Arrived at campaigns page");
	}
	@When("user click on create campaign button")
	public void user_click_on_create_campaign_button() {
		 System.out.println("clicked on campaign button");
	}
	@When("user enters information")
	public void user_enters_information() {
		System.out.println("entered details");
	}
	@Then("campaign should get created")
	public void campaign_should_get_created() {
		System.out.println("campaign created sucessfully");
	}

	@When("user clicks on schedule campaign")
	public void user_clicks_on_schedule_campaign() {
		System.out.println("entered schedule info");
	}
	@When("user enters the schedule time")
	public void user_enters_the_schedule_time() {
	    
	}
	@Then("campaign should get scheduled")
	public void campaign_should_get_scheduled() {
		System.out.println("schedule validated!!");
	}
	
	@When("user click on sent count")
	public void user_click_on_sent_count() {
	    System.out.println("Clicked on sent count");
	}
	@Then("user should see the count of email triggered")
	public void user_should_see_the_count_of_email_triggered() {
		System.out.println("sent count validated");
	}


}

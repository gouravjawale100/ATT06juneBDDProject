package steps;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class LoginWithDataSteps {
	
	@Given("user is at login page")
	public void user_is_at_login_page() {
	 System.out.println("Arrived at login page"); 
	}
	@When("user enters username as {string}")
	public void user_enters_username_as(String uname) {
	    System.out.println("entered username as : "+ uname );
	}
	@When("user enters password as {string}")
	public void user_enters_password_as(String pwd) {
	   System.out.println("Entered password as "+pwd);
	}
	@When("user clicks on login {int} button with size {double} pixel")
	public void user_clicks_on_login_button(int buttonNumber, double size ) {
	    System.out.println("Clicked on login");
	    System.out.println("selected button number value is "+buttonNumber);
	    System.out.println("Size of button is : "+size);
	}
	@Then("user should be logged in")
	public void user_should_be_logged_in() {
	    System.out.println("Login validated!!!");
	}


}

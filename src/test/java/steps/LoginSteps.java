package steps;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class LoginSteps {
	
	@Given("I am at the login page")
	public void navToLogin()
	{
		System.out.println("Navigated to login page!!!");
		System.out.println("Navigated to login page!!!");
	}

	@When("I enter the username")
	public void enteringUsername()
	{
		System.out.println("username entered!!");
		
	}
	
	@When("I enter the password")
	public void enteringPwd()
	{
		System.out.println("Password Entered!!");
	}
	
	@When("I click on login button")
	public void clickOnLogin()
	{
		System.out.println("Clicked on login");
	}
	
	@Then("I should be able to login")
	public void validateLogin()
	{
		System.out.println("Login validated!!");
	}
	
	
//	@Given("I am at the login page")
//	public void gotoLogin()
//	{
//		System.out.println("arrived at the login page!!!");
//	}
	
	@Then("page title should displayed")
	public void validateTitle()
	{
		System.out.println("Title validated");
	}

	
	
	

}

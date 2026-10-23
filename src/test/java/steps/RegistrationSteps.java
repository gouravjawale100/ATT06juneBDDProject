package steps;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

import java.util.List;
import java.util.Map;

import io.cucumber.datatable.DataTable;

public class RegistrationSteps {
	
	@Given("user is at accounts page")
	public void user_is_at_accounts_page() {
	   System.out.println("navigated to accounts");
	}
	@When("user enters the following data")
	public void user_enters_the_following_data(DataTable dataTable) {
		
System.out.println("******************* Using List Approach ***************");
		List<List<String>> data = dataTable.asLists();
		
		List<String> zerothIndexPositionList = data.get(0);
		
		String email = zerothIndexPositionList.get(2);
		
		System.out.println("Email value is : "+email);
		
		String phoneNumber = zerothIndexPositionList.get(3);
		
		System.out.println(phoneNumber);
		
		String lastName = data.get(1).get(1);
		
		System.out.println(lastName);
		
		
		for(List<String> lists : data)
		{
			for(int i=0;i<lists.size(); i++)
			{
				String value = lists.get(i);
				
				System.out.println(value);
			}
		}
		
		
		
		
		
System.out.println("******************* Using Map Approach ***************");
		
List<Map<String, String>> dataMap = dataTable.asMaps();

Map<String, String> zerothIndexAsPerMap = dataMap.get(0);

String lastNameOfZerothIndex = zerothIndexAsPerMap.get("lastname");

System.out.println(lastNameOfZerothIndex);




	}
	@When("user clicks on submit button")
	public void user_clicks_on_submit_button() {
	   System.out.println("Clicked on submit");
	}
	@Then("user should get confirmation")
	public void user_should_get_confirmation() {
	   System.out.println("Confirmation received!!");
	}

}

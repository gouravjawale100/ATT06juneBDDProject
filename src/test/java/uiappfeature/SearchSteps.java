package uiappfeature;

import org.testng.Assert;

import drivermanager.DriverFactory;
import drivermanager.PageFactoryManager;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.SearchPage;

public class SearchSteps {
	SearchPage searchPageObject;

	public SearchSteps() {
		searchPageObject = new PageFactoryManager().getSearchPageObject(DriverFactory.getDriver());

	}

	@When("user search the {string} in the text field")
	public void user_search_the_in_the_text_field(String string) {

		searchPageObject.searchProduct(string);

	}

	@Then("mobile search results should displayed")
	public void mobile_search_results_should_displayed() {
		boolean isDisplayed = searchPageObject.isMobilePhoneDisplayed();

		Assert.assertEquals(isDisplayed, true);
	}
}

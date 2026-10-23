package uiappfeature;

import java.io.IOException;

import org.openqa.selenium.WebDriver;
import org.testng.Assert;

import drivermanager.DriverFactory;
import drivermanager.PageFactoryManager;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.HomePage;
import utility.ReadProperty;

public class HomePageSteps {
	
	HomePage homePageObject;

	public HomePageSteps() {
		homePageObject = new PageFactoryManager().getHomePageObject(DriverFactory.getDriver());

	}

	@Given("user is at landing page")
	public void user_is_at_landing_page() throws IOException, InterruptedException {
		WebDriver driver = DriverFactory.getDriver();

		driver.get(ReadProperty.getPropertyData("testsiteurl"));
		
		Thread.sleep(2000);
		
		driver.navigate().refresh();
	}

	@Then("page title should should contains {string}")
	public void page_title_should_should_contains(String string) {

		String completeTitleOfPage = homePageObject.getTitleOfPage();

		boolean isPresent = completeTitleOfPage.contains(string);

		Assert.assertEquals(isPresent, true);
	}

	@Then("cart icon should get displayed")
	public void cart_icon_should_get_displayed() {
		boolean isCartIconDisplayed = homePageObject.isCartIconDisplayed();

		Assert.assertEquals(isCartIconDisplayed, true);

	}

	@When("user clicks on kids deal")
	public void user_clicks_on_kids_deal() {
		homePageObject.checkOutDealSection();

	}

	@Then("user should redirect to kids deal page")
	public void user_should_redirect_to_kids_deal_page() {
		boolean isBrandNameVisible = homePageObject.verifyBrandName();

		Assert.assertEquals(isBrandNameVisible, true);

	}

}

package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class SearchPage extends BasePage {

	
WebDriver driver;
	
	
	@FindBy(xpath = "//*[@id='twotabsearchtextbox']")
	private WebElement searchTextBox;
	
	@FindBy(xpath = "//*[@id='nav-search-submit-button']")
	private WebElement searchButton;
	
	@FindBy(xpath = "//*[@role='listitem']//*[contains(text(),'Samsung Galaxy M07 Mobile')]")
	private WebElement mobilePhone;
	
	
	public SearchPage(WebDriver driver)
	{
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	
	public void searchProduct(String product)
	{
		clearAndSendKeys(searchTextBox, product);
		
		click(searchButton);
	}
	
	
	public boolean isMobilePhoneDisplayed()
	{
		waitForVisibilityOfElement(mobilePhone);
		
		boolean isDisplaying = mobilePhone.isDisplayed();
		
		return isDisplaying;
	}
	
	
	
}

package pages;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class HomePage extends BasePage {
	WebDriver driver;
	
	
	@FindBy(xpath = "//*[@id='nav-cart123']")
	private WebElement cartIcon;
	
	@FindBy(xpath = "//*[@alt='Pools']/parent::a")
	private WebElement dealsSection;
	
	@FindBy(xpath = "//*[@class='a-list-item']//span[@dir='auto'and text()='Intex']")
	private WebElement brandElement;
	
	
	public HomePage(WebDriver driver)
	{
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	public String getTitleOfPage()
	{
		String title = driver.getTitle();
		
		return title;
	}
	
	public boolean isCartIconDisplayed()
	{
		boolean isDisplaying = cartIcon.isDisplayed();
		
		return isDisplaying;
		
		
	}
	
	
	public void checkOutDealSection()
	{
		WebElement element = waitForVisibilityOfElement(dealsSection);
		
//		click(element);
		
		JavascriptExecutor js = (JavascriptExecutor)driver;
		
		js.executeScript("arguments[0].click();", element);
		
		
	}
	
	public boolean verifyBrandName()
	{
		WebElement element = waitForVisibilityOfElement(brandElement);
		
		boolean isVisible = element.isDisplayed();
		
		return isVisible;
	}
	
	
	
	

}

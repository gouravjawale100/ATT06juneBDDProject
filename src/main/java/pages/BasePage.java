package pages;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class BasePage {
	
	private	WebDriverWait wait;

	
	public BasePage(WebDriver driver)
	{
		wait = new WebDriverWait(driver, Duration.ofSeconds(60));
	}
	
	
	public WebElement waitForVisibilityOfElement(WebElement element)
	{
		
		element = wait.until(ExpectedConditions.visibilityOf(element));
	
		return element;
	}
	
	public WebElement waitForElementToBeClickable(WebElement element)
	{
	element	= wait.until(ExpectedConditions.elementToBeClickable(element));
	
	return element;
		
	}
	
	public void click(WebElement element)
	{
		element = waitForElementToBeClickable(element);
		
		element.click();
	}
	
	public void clearAndSendKeys(WebElement element, String textToBeTyped)
	{
		element = waitForVisibilityOfElement(element);
		
		element.clear();
		
		element.sendKeys(textToBeTyped);
	}
	
	

}

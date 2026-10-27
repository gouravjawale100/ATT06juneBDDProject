package uiappfeature;

import java.io.IOException;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import drivermanager.DriverFactory;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import io.cucumber.java.Status;
import utility.ReadProperty;

public class ApplicationHooks {
	
	
	@Before
	public void launchBrowser() throws IOException
	{
		DriverFactory df = new DriverFactory();
		
		String browserNameValue = ReadProperty.getPropertyData("browserName");
		
		String browserNameFromCommandPrompt = System.getProperty("cliBrowser");
		
		
		System.out.println("Value from command prompt is : "+browserNameFromCommandPrompt);
		
		if(browserNameFromCommandPrompt != null)
		{
			browserNameValue = browserNameFromCommandPrompt;
		}


		String environmentValue  = System.getProperty("env");

		System.out.println("The value of env received is :"+environmentValue);
		
		WebDriver driver = df.initBrowser(browserNameValue);
		
		
		
		driver.manage().window().maximize();
	}
	
	@After(order = 2)
	public void tearDown(Scenario scenario)
	{
		Status statusOfScenario = scenario.getStatus();
		
		System.out.println(statusOfScenario);
		
		boolean isScenarioFailed = scenario.isFailed();
		
		if(isScenarioFailed)
		{
			TakesScreenshot ts = (TakesScreenshot)DriverFactory.getDriver();
			
			byte[] source = ts.getScreenshotAs(OutputType.BYTES);
			
			scenario.attach(source, "image/png", scenario.getName());
		}
	}
	
	
	
	@After(order=1)
	public void quitBrowser()
	{
		DriverFactory.getDriver().quit();
	}

}

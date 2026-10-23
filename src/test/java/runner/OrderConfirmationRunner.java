package runner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
		
		features = {"src\\test\\resources\\appfeatures\\Orderconfirmation.feature"},
		
		glue = {"steps"},
		
		plugin = {"pretty"}
		
		
		
		
		)



public class OrderConfirmationRunner extends AbstractTestNGCucumberTests{

}

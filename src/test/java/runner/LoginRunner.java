package runner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
		
		features = {"C:\\Users\\Gourav\\eclipse-workspace\\ATT06JuneBDDCucumberBasics\\src\\test\\resources\\appfeatures\\Login.feature"},
		
		glue = {"steps"} 
		
		)

public class LoginRunner extends AbstractTestNGCucumberTests{

}

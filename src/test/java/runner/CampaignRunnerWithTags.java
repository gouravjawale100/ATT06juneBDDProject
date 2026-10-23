package runner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
		
		features = {"src\\test\\resources\\appfeatures"},
		
		glue = {"steps", "hooks"},
		
		plugin = {"pretty"},
		
		tags = "@campaigns",
		
		publish = false,
		
		dryRun = true
			
		)



public class CampaignRunnerWithTags extends AbstractTestNGCucumberTests {

}

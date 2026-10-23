package uiappfeature;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;
import java.time.Instant;

import org.testng.annotations.AfterSuite;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
		
		features = {"src\\test\\resources\\uiappfeature"},
		
		glue = {"uiappfeature"},
		
		plugin = {"pretty", "html:target/cucumberreport/report.html",
				
					"rerun:target/failedrun.txt",
					"json:target/jsonreport.json"
		},
		
		publish = true,
		
		tags = "@sanity or @regression"
	
		)

public class AmazonTestRunner extends AbstractTestNGCucumberTests{
	
	
	
	@AfterSuite
	public void renameReportToLatestTimeStamp() throws IOException
	{
		String value = Instant.now() .toString().replace(":", "_");
		
		File destination = new File("target/cucumberreport/report_"+value+".html");
		
		File source = new File("target/cucumberreport/report.html");
		
		if(source.exists())
		{
		Files.move(source.toPath(), destination.toPath(), StandardCopyOption.REPLACE_EXISTING);
		}
		

	}

}

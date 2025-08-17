package testRunner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;



@CucumberOptions(features = "src/test/java/features",
				 glue = "stepDefinations",
				 monochrome = true,
				 plugin= {"pretty", "html:reports/myreport.html",
						  "com.aventstack.extentreports.cucumber.adapter.ExtentCucumberAdapter:"
						}
				)
public class TestRunner extends AbstractTestNGCucumberTests{

	


}

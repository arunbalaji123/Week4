package testRunner;

import io.cucumber.testng.CucumberOptions;
import io.cucumber.testng.AbstractTestNGCucumberTests;
	
	@CucumberOptions(features="src/test/java/feature/Feature_pet.feature",
	glue="stepDefinition" , plugin= {"pretty", "html:target/report.html"} , monochrome =true)
	
	public class TestRunner_Pet extends AbstractTestNGCucumberTests {
		
	}


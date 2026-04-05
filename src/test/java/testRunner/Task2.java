package testRunner;



import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
        features = "src/test/java/feature/Task2.feature",
        glue = "stepDefinition",
        tags="@multi",
        plugin = {"pretty", "html:target/report2.html"},
        monochrome = true
)
public class Task2 extends AbstractTestNGCucumberTests {
	
}
package testRunner;



import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
        features = "src/test/java/feature/task1.feature",
        glue = "stepDefinition",
        tags="@single",
        plugin = {"pretty", "html:target/report2.html"},
        monochrome = true
)
public class Task1 extends AbstractTestNGCucumberTests {
	
}

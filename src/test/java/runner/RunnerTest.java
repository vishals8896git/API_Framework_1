package runner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
		features="src/test/java/featureFiles/employeeAPI.feature",
		glue="steps",
		monochrome=true,
		dryRun=true,
		tags="@EmployeeAPI"
		)
public class RunnerTest extends AbstractTestNGCucumberTests{

}

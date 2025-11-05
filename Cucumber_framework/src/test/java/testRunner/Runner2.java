package testRunner;

import org.junit.runner.RunWith;

import cucumber.api.CucumberOptions;
import cucumber.api.junit.Cucumber;
import cucumber.api.testng.AbstractTestNGCucumberTests;

@RunWith(Cucumber.class)
@CucumberOptions(dryRun = false,
features = {"./featurefiles/OrangeHrm.feature"},
glue = {"stepDefination"},tags = ("@addemp"),
plugin = {"pretty","html:target/Empreport/cucumber",
		"junit:target/Empreport/cucumber.xml",
		"json:target/Empreport/cucumber.json"})
public class Runner2  extends AbstractTestNGCucumberTests{

}

package testRunner;

import org.junit.runner.RunWith;

import cucumber.api.CucumberOptions;
import cucumber.api.junit.Cucumber;
import cucumber.api.testng.AbstractTestNGCucumberTests;

@RunWith(Cucumber.class)
@CucumberOptions(dryRun = false,
features = {"./featurefiles/OrangeHrm.feature"},monochrome = true,
glue = {"stepDefination"},tags = ("@validdata,@Multipedata"),
plugin = {"pretty","html:target/loginreport/cucumber",
		"junit:target/loginreport/cucumber.xml",
		"json:target/loginreport/cucumber.json"})
public class Runner1 extends AbstractTestNGCucumberTests{

}

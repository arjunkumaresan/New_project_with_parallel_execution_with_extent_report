package Runner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;



@CucumberOptions( features = "@target/rerun.txt",   //  Read failed scenarios
        glue = {"Stepdefinitions","Hooks"},
        monochrome = true,
        plugin = {
                "pretty",
                "html:target/reports/FailedReport.html"})
public class Failedrunner extends AbstractTestNGCucumberTests {
}

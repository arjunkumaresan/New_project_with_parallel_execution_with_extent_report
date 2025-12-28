package Runner;



import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;
import org.testng.annotations.DataProvider;


@CucumberOptions(
        features = "src/test/resources/Features/Login.feature",glue={"Stepdefinitions","Hooks"},
        monochrome = true,dryRun = false,
        plugin={"pretty","html:target/reports/reports.html",
        "rerun:target/rerun.txt"
        }
)
public class Testrunner extends AbstractTestNGCucumberTests {
  @Override
  @DataProvider(parallel = true)
  public Object [][] scenarios()
  {
          return super.scenarios();
  }
}

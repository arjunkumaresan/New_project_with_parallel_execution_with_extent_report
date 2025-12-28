package Hooks;


import Utilities.Configreader;
import Utilities.Driverfactory;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
//import org.openqa.selenium.WebDriver;

import java.util.Properties;

public class Hooks {
    //public static WebDriver driver;

    @Before
    public void setup()
    {
        Properties prop= Configreader.initializeproperties();
        Driverfactory.Initializebrowser(prop.getProperty("browser"));
        Driverfactory.getDriver().get(prop.getProperty("url"));
    }
    @After
    public void teardown(Scenario scenario)
    {
       String scenario_name=scenario.getName().replaceAll(" ","_");
       if(scenario.isFailed())
       {
           byte[] screenshot=((TakesScreenshot)Driverfactory.getDriver()).getScreenshotAs(OutputType.BYTES);
           scenario.attach(screenshot,"image.png",scenario_name);
       }
       Driverfactory.quitDriver();
    }

}

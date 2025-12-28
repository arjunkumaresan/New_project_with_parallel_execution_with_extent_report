package Stepdefinitions;

import Pages.Accountpage;
import Pages.Loginpage;
import Utilities.Driverfactory;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.Assert;
import org.openqa.selenium.WebDriver;

public class Login {

    WebDriver driver;
    public Loginpage loginpage;
    public Accountpage accnt_page;
    @Given("User is on login page")
    public void user_is_on_login_page() {
        driver= Driverfactory.getDriver();
        loginpage=new Loginpage(driver);
    }

    @When("User enter the valid username {string} and password {string}")
    public void user_enter_the_valid_username_and_password(String v_email, String v_pwd){
        loginpage.enteremail(v_email);
        loginpage.enterpwd(v_pwd);
        accnt_page=loginpage.login_btn();
    }
    @Then("User should be in logged in successfully")
    public void user_should_be_in_logged_in_successfully() {
        Assert.assertTrue(accnt_page.successmessageverification());
    }
    @When("User enter the invalid {string} username and password {string}")
    public void user_enter_the_invalid_username_and_password(String in_email, String in_pwd) {
     loginpage.enteremail(in_email);
     loginpage.enterpwd(in_pwd);
     loginpage.login_btn();
    }
    @Then("User should not be logged in successfully")
    public void user_should_not_be_logged_in_successfully() {
        Assert.assertTrue(loginpage.warningmessage_vrfctn().contains("Warning: No match for E-Mail Address and/or Pwd."));

    }

}

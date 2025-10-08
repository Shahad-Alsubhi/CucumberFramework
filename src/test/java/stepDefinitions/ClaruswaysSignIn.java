package stepDefinitions;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.SignInClarusways;
import utilities.Driver;

public class ClaruswaysSignIn {

    SignInClarusways signInClarusways=new SignInClarusways();
    @Given("user navigate to {string}")
    public void user_navigate_to(String string) {
        Driver.getDriver().get(string);

    }
    @When("user enter {string} as username")
    public void user_enter_as_username(String string) {
       signInClarusways.enterUsername(string);
    }
    @When("user enter {string} as password")
    public void user_enter_as_password(String string) {
        signInClarusways.enterPassword(string);

    }
    @When("user clicks on sign in button")
    public void user_clicks_on_sign_in_button(){
        signInClarusways.clickLogin();
    }

    @Then("user verifies {string} is displayed")
    public void user_verifies_is_displayed(String string) {
     signInClarusways.verifyErrorMessage(string);
    }

    @Then("user closes browser")
    public void user_closes_browser() {
        Driver.quitDriver();
    }

}

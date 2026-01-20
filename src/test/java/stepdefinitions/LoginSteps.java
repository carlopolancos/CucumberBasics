package stepdefinitions;

import io.cucumber.java.PendingException;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class LoginSteps {

    @Given("user navigates to facebook website")
    public void user_navigates_to_facebook_website() {
        System.out.println("@Given - user navigates to facebook website");
    }

    @When("user validates the homepage title")
    public void user_validates_the_homepage_title() {
        System.out.println("@When - user validates the homepage title");
    }

    @Then("user enters {string} username")
    public void user_enters_username(String username) {
        System.out.println("@Then - user enters " + username + " username");
    }

    @And("user enters {string} password")
    public void user_enters_password(String username) {
        System.out.println("@And - user enters " + username + " password");
    }

    @And("user clicks on the sign in button")
    public void user_clicks_on_the_sign_in_button() {
        System.out.println("@And - user clicks on the sign in button");
    }
}

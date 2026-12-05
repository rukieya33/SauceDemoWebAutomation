package steps;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.serenitybdd.junit5.SerenityJUnit5Extension;
import net.serenitybdd.annotations.Managed;
import org.junit.jupiter.api.extension.ExtendWith;

import static org.hamcrest.MatcherAssert.assertThat;

import pages.LogoutPage;
import static org.hamcrest.Matchers.is;

@ExtendWith(SerenityJUnit5Extension.class)
public class LogoutStepDefs {

    @Managed
    LogoutPage logoutPage;

    @Given("i am loggedin")
    public void iAmLoggedin() {
       logoutPage.open();
    }

    @When("i click the logout button")
    public void iClickTheLogoutButton() {
        logoutPage.logoutCurrentUser();
    }

    @Then("i should be redirected to the login page")
    public void iShouldBeRedirectedToTheLoginPage() {
        assertThat(logoutPage.getDriver().getCurrentUrl(), is("https://www.saucedemo.com/"));
    }
}

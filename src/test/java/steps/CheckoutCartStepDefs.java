package steps;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.serenitybdd.junit5.SerenityJUnit5Extension;
import net.thucydides.core.annotations.Managed;
import org.junit.jupiter.api.extension.ExtendWith;
import pages.CheckoutCartPage;
import pages.CheckoutCartPageFour;
import pages.CheckoutCartPageThree;
import pages.CheckoutCartPageTwo;

import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.*;

@ExtendWith(SerenityJUnit5Extension.class)
public class CheckoutCartStepDefs {

    @Managed
    CheckoutCartPage checkoutCartPage;


    @Managed
    CheckoutCartPageTwo checkoutCartPageTwo;

    @Managed
    CheckoutCartPageThree checkoutCartPageThree;

    @Managed
    CheckoutCartPageFour checkoutCartPageFour;


    private int numberOfItemsInCart = 0;

    @Given("i click on the cart that does not have zero")
    public void iClickOnTheCartThatDoesNotHaveItems() {
        checkoutCartPage.open();
        numberOfItemsInCart =  checkoutCartPage.getNumProductsInCart();
    }

    @When("i click the checkout button")
    public void iClickTheCheckoutButton() {
       checkoutCartPage.checkoutProducts();
    }

    @And("i enter my personal details with first_name {string}, last_name {string} and postcode {string}")
    public void iEnterMyPersonalDetailsWithFirst_nameLast_nameAndPostCode(String firstName, String lastName, String postcode) {
       checkoutCartPageTwo.open();
       checkoutCartPageTwo.sendPersonalDetails(firstName, lastName, postcode);

    }

    @And("then click the continue button")
    public void thenClickTheContinueButton() {
       checkoutCartPageTwo.sendDetails();
    }

    @Then("i should be presented with a checkout overview")
    public void iShouldBePresentedWithACheckoutOverview() {
        assertThat(numberOfItemsInCart, not(0));
        checkoutCartPageThree.open();
        String overview = checkoutCartPageThree.getCheckoutOverview();
        assertThat(overview, containsString("Payment"));
    }

    @And("when i click the finish button")
    public void whenIClickTheFinishButton() {
        checkoutCartPageThree.payItems();
    }

    @Then("i should see the message {string}")
    public void iShouldSeeTheMessage(String message) {
        assertThat(checkoutCartPageFour.getOrderMessage(), is(message));
    }
}

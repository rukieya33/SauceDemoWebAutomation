package steps;


import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.serenitybdd.junit5.SerenityJUnit5Extension;
import net.serenitybdd.annotations.Managed;
import org.junit.jupiter.api.extension.ExtendWith;
import pages.ProductDetialsPage;

import java.util.Objects;

import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.*;

@ExtendWith(SerenityJUnit5Extension.class)
public class ProductDetailsStepDefs {

    @Managed
    ProductDetialsPage productDetialsPage;

    @Given("i am on the All Products Page")
    public void iAmOnTheAllProductsPage() {
       productDetialsPage.open();
    }

    @When("i click on a title for the product id")
    public void iClickOnATitleForTheProductId() {
      productDetialsPage.getSpecificInventory();
    }

    @When("i click on a title for the incorrect or not known product id")
    public void iClickOnATitleForTheIncorrectOrNotKnownProductId() {
        productDetialsPage.getSpecificInventory();
    }
    @Then("i should be redirected to the Product details page for the product with the given id {int}")
    public void iShouldBeRedirectedToTheProductDetailsPageForTheProductWithTheGivenId(int productId) {
       assertThat(productDetialsPage.getDriver().getCurrentUrl(), containsString(String.valueOf(productId)));
    }

    @Then("a not found message with the status code should be displayed for id {string}")
    public void aNotFoundMessageWithTheStatusCodeShouldBeDisplayedForId(String productId) {
        if(Objects.equals(productDetialsPage.getDriver().getCurrentUrl(), "https://www.saucedemo.com/inventory-item.html?id=" + productId)) {
            assertThat(productDetialsPage.getNotFoundMessage(), containsString("ITEM NOT FOUND"));
        }
    }
}

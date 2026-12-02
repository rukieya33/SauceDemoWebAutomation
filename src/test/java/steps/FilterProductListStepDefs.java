package steps;

import io.cucumber.java.PendingException;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.serenitybdd.junit5.SerenityJUnit5Extension;
import net.thucydides.core.annotations.Managed;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentMatchers;
import org.openqa.selenium.WebElement;
import pages.FilterProductListPage;

import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.List;

import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.*;
import static org.mockito.ArgumentMatchers.matches;

@ExtendWith(SerenityJUnit5Extension.class)
public class FilterProductListStepDefs {

    FilterProductListPage filterProductListPage;

    private String sortBy = "";

    @Given("i am on the product page to filer the product list")
    public void iAmOnTheProductPageToFilerTheProductList() {
        filterProductListPage.open();
    }

    @When("i select a filter option {string}")
    public void iSelectAFilterOption(String filter) {
        filterProductListPage.setFilterOption(filter);
    }

    @Then("the a list of products should be displayed in ascending order for this filter option")
    public void theAListOfProductsShouldBeDisplayedInAscendingOrderForThisFilterOption() {
        sortBy = "Naming";
        List<String> list = filterProductListPage.getListOfFilteredProducts(sortBy);
        Arrays.sort(list.toArray(), Collections.reverseOrder());
        assertThat(filterProductListPage.getListOfFilteredProducts(sortBy).toArray(), is(list.toArray()));
    }

    @Then("the a list of products should be displayed in descending order for this filter option")
    public void theAListOfProductsShouldBeDisplayedInDescendingOrderForThisFilterOption() {

        sortBy = "Naming";
        List<String> list = filterProductListPage.getListOfFilteredProducts(sortBy);
        Arrays.sort(list.toArray());
        assertThat(filterProductListPage.getListOfFilteredProducts(sortBy).toArray(), is(list.toArray()));
    }

    @Then("the a list of products should be displayed in ascending order of price for this filter option")
    public void theAListOfProductsShouldBeDisplayedInAscendingOrderOfPriceForThisFilterOption() {
        sortBy = "Price";
        List<String> list = filterProductListPage.getListOfFilteredProducts(sortBy);
        Arrays.sort(list.toArray());
        assertThat(filterProductListPage.getListOfFilteredProducts(sortBy).toArray(), is(list.toArray()));
    }

    @Then("the a list of products should be displayed in descending order of price for this filter option")
    public void theAListOfProductsShouldBeDisplayedInDescendingOrderOfPriceForThisFilterOption() {
        sortBy = "Price";
        List<String> list = filterProductListPage.getListOfFilteredProducts(sortBy);
        Arrays.sort(list.toArray(), Collections.reverseOrder());
        assertThat(filterProductListPage.getListOfFilteredProducts(sortBy).toArray(), is(list.toArray()));
    }
}

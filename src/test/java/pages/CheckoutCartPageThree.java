package pages;

import net.serenitybdd.core.pages.PageObject;
import net.thucydides.core.annotations.DefaultUrl;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

@DefaultUrl("https://www.saucedemo.com/checkout-step-two.html")
public class CheckoutCartPageThree extends PageObject {

    @FindBy(id = "checkout_summary_container")
    private WebElement checkoutSummaryContainer;


    @FindBy(id = "finish")
    private WebElement finishButton;

    public String getCheckoutOverview(){
        return checkoutSummaryContainer.findElement(By.tagName("div")).getText();
    }

    public void payItems(){
        finishButton.click();
    }
}

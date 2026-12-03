package pages;


import net.serenitybdd.core.pages.PageObject;
import net.thucydides.core.annotations.DefaultUrl;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

@DefaultUrl("https://www.saucedemo.com/checkout-step-one.html")
public class CheckoutCartPageTwo extends PageObject {

    @FindBy(id = "first-name")
    private WebElement firstName;

    @FindBy(id = "last-name")
    private WebElement lastName;

    @FindBy(id = "postal-code")
    private WebElement postalCode;

    @FindBy(className = "submit-button")
    private WebElement submitButton;



    public void sendPersonalDetails(String firstName, String lastName, String postcode) {
        this.firstName.sendKeys(firstName);
        this.lastName.sendKeys(lastName);
        postalCode.sendKeys(postcode);
    }


    public void sendDetails(){
        submitButton.click();
    }
}

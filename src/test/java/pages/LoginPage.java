package pages;


import net.serenitybdd.annotations.DefaultUrl;
import net.thucydides.core.pages.PageObject;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

@DefaultUrl("https://www.saucedemo.com/")
public class LoginPage extends PageObject {

    @FindBy(id = "user-name")
    private WebElement authEmail;

    @FindBy(id = "password")
    private WebElement authPassword;

    @FindBy(id = "login-button")
    private WebElement signInSubmit;

    @FindBy(className = "error-message-container")
    private WebElement errorMessage;

    public void setLoginDetails(String email, String password ){
        authEmail.sendKeys(email);
        authPassword.sendKeys(password);
    }

    public void signIn(){
        signInSubmit.click();
    }

    public String getErrorMessage(){
        return errorMessage.getText();
    }
}

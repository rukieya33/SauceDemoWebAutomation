package pages;

import net.serenitybdd.annotations.DefaultUrl;
import net.serenitybdd.core.annotations.findby.FindBy;
import net.serenitybdd.core.pages.PageObject;
import org.openqa.selenium.WebElement;


@DefaultUrl("https://www.saucedemo.com/inventory.html")
public class LogoutPage extends PageObject {

    @FindBy(id = "react-burger-menu-btn")
    WebElement reactBurgerMenuButton;

    @FindBy(id = "logout_sidebar_link")
    WebElement logoutButton;


    public void logoutCurrentUser(){
        reactBurgerMenuButton.click();
        logoutButton.click();
    }
}

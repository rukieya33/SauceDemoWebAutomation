package pages;

import net.serenitybdd.core.pages.PageObject;
import net.thucydides.core.annotations.DefaultUrl;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import java.util.List;

@DefaultUrl("https://www.saucedemo.com/cart.html")
public class CheckoutCartPage extends PageObject {

    @FindBy(className = "cart_list")
    private WebElement cartList;

    @FindBy(id = "checkout")
    private WebElement checkoutButton;

    public int getNumProductsInCart(){
        return List.of(cartList.findElements(By.className("cart_item"))).size();
    }

    public void checkoutProducts(){
        checkoutButton.click();
    }
}

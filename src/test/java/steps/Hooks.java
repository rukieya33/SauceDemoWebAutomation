package steps;

import io.cucumber.java.Before;
import pages.AddToCartPage;
import pages.LoginPage;

public class Hooks {
    private final LoginPage loginPage = new LoginPage();
    private final AddToCartPage addToCartPage = new AddToCartPage();

    @Before("@needsLogin")
    public void autoLogin() {
        loginPage.open();
        loginPage.setLoginDetails("standard_user", "secret_sauce");
        loginPage.signIn();
    }

    @Before("@needsAddProductToCart")
    public void autoAddToCart() {
        addToCartPage.open();
        addToCartPage.addProduct();
    }
}
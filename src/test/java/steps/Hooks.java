package steps;

import io.cucumber.java.Before;
import pages.LoginPage;

public class Hooks {
    private final LoginPage loginPage = new LoginPage();

    @Before("@needsLogin")
    public void autoLogin() {
        loginPage.open();
        loginPage.setLoginDetails("standard_user", "secret_sauce");
        loginPage.signIn();
    }
}
package stepdefinitions;

import io.cucumber.java.en.*;
import pages.LoginPage;
import utils.PlaywrightFactory;

import static org.junit.Assert.assertTrue;

public class LoginSteps {
    private LoginPage loginPage;

    @Given("El usuario abre OrangeHRM")
    public void abrirStio(){
        loginPage = new LoginPage(PlaywrightFactory.page);
        loginPage.openLoginPage();
    }
    @When("Ingresa usuario y contraseña validos")
    public void ingresaCredenciales(){
        loginPage.login("Admin", "admin123");
    }
    @Then("Visualiza el dashboard")
    public void validarDashboard(){
        System.out.println("URL ACTUAL: "+ PlaywrightFactory.page.url());
        assertTrue(PlaywrightFactory.page.url().contains("dashboard"));
    }
}

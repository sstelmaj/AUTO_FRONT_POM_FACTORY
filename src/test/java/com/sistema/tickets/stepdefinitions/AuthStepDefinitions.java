package com.sistema.tickets.stepdefinitions;

import com.sistema.tickets.pages.RegistroPage;
import com.sistema.tickets.pages.LoginPage;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import org.assertj.core.api.Assertions;

public class AuthStepDefinitions {

    RegistroPage registroPage;
    LoginPage loginPage;

    @Given("que el usuario se registra en el sistema")
    public void registrarUsuario() {
        registroPage.open();
        registroPage.completarRegistro("Sebastian", "seba@test.com", "@Password12345678");
    }

    @Given("que el usuario inicia sesion con sus credenciales")
    public void iniciarSesion() {
        loginPage.open();
        loginPage.ingresarCredenciales("seba@test.com", "@Password12345678");
        loginPage.clickEnIngresar();
    }

    // ── auth.feature: "Then debería ver el dashboard principal" ────────────────
    @Then("deberia ver el dashboard principal")
    public void deberiaVerElDashboardPrincipal() {
        Assertions.assertThat(loginPage.getDriver().getCurrentUrl())
                .as("Se esperaba navegar al dashboard tras el login")
                .contains("tickets");
    }
}
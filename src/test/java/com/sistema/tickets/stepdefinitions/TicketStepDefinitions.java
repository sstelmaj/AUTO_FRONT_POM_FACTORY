package com.sistema.tickets.stepdefinitions;

import com.sistema.tickets.pages.TicketPage;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.assertj.core.api.Assertions;

public class TicketStepDefinitions {

    TicketPage ticketPage;

    @When("crea un nuevo ticket con titulo {string} y descripcion {string}")
    public void creaUnNuevoTicket(String titulo, String descripcion) {
        ticketPage.abrirFormularioCreacion();
        ticketPage.llenarDatosTicket(titulo, descripcion);
        ticketPage.guardarTicket();
    }

    @Then("el ticket deberia visualizarse en la lista de mis tickets")
    public void elTicketDeberiaVisualizarse() {
        Assertions.assertThat(ticketPage.estaPresenteElTicket("Error en servidor"))
                .as("El ticket no se encontro en la lista")
                .isTrue();
    }

    @When("el usuario elimina el ticket con titulo {string}")
    public void elUsuarioEliminaElTicket(String titulo) {
        ticketPage.eliminarTicketPorTitulo(titulo);
        ticketPage.confirmarEliminacionEnModal();
    }

    @Then("el ticket ya no deberia aparecer en la lista")
    public void elTicketYaNoDeberiaAparecer() {
        Assertions.assertThat(ticketPage.elTicketNoExiste("Error en servidor"))
                .as("El ticket todavia aparece en la lista")
                .isTrue();
    }
}
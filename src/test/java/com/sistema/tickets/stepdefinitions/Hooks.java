package com.sistema.tickets.stepdefinitions;

import com.sistema.tickets.pages.TicketPage;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;

public class Hooks {

    TicketPage ticketPage;

    @Before
    public void antesDeEscenario(Scenario scenario) {
        System.out.println("▶ Iniciando escenario: " + scenario.getName());
    }

    @After
    public void despuesDeEscenario(Scenario scenario) {
        System.out.println("■ Finalizando escenario: " + scenario.getName()
                + " | Estado: " + scenario.getStatus());
    }

    @After("@tickets")
    public void limpiarDatosDeTicket(Scenario scenario) {
        String tituloABorrar = "Error en servidor";
        
        try {
            if (ticketPage.estaPresenteElTicket(tituloABorrar)) {

                ticketPage.eliminarTicketPorTitulo(tituloABorrar);
                ticketPage.confirmarEliminacionEnModal();
                System.out.println("Limpieza: Ticket eliminado y confirmado.");
            }
        } catch (Exception e) {
            System.out.println("No se pudo completar la limpieza: " + e.getMessage());
        }
    }
}

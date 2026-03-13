package com.sistema.tickets.pages;

import net.serenitybdd.core.pages.PageObject;
import net.serenitybdd.annotations.DefaultUrl;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

@DefaultUrl("http://localhost:3000/tickets")
public class TicketPage extends PageObject {

    @FindBy(id = "ticket-title")
    private WebElement inputTitle;

    @FindBy(id = "ticket-description")
    private WebElement inputDescription;

    @FindBy(css = "button.form-button")
    private WebElement btnCrearTicket;

    private final String BOTON_ELIMINAR_LISTA = "//div[contains(@class,'ticket-item')][.//h3[contains(text(),'%s')]]//button[contains(@class,'delete-button')]";
    private final String BTN_CONFIRMAR_ELIMINAR = "button.confirm-btn--delete";

    public void abrirFormularioCreacion() {
        getDriver().get("http://localhost:3000/tickets/new");
        waitFor(inputTitle);
    }

    public void llenarDatosTicket(String titulo, String descripcion) {
        $(inputTitle).type(titulo);
        $(inputDescription).type(descripcion);
    }

    public void guardarTicket() {
        btnCrearTicket.click();
    }

    public void eliminarTicketPorTitulo(String titulo) {
        String xpathReal = String.format(BOTON_ELIMINAR_LISTA, titulo);
        $(xpathReal).click();
    }

    public void confirmarEliminacionEnModal() {
        WebDriverWait wait = new WebDriverWait(getDriver(), Duration.ofSeconds(5));
        WebElement confirmBtn = wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector(BTN_CONFIRMAR_ELIMINAR)));
        evaluateJavascript("arguments[0].click();", confirmBtn);
    }

    public boolean elTicketNoExiste(String titulo) {
        waitForAbsenceOf(String.format("//h3[contains(text(),'%s')]", titulo));
        return !containsText(titulo);
    }

    public boolean estaPresenteElTicket(String titulo) {
        return containsText(titulo);
    }
}
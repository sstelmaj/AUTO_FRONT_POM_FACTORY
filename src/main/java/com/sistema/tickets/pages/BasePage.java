package com.sistema.tickets.pages;

import net.serenitybdd.core.pages.PageObject;

/**
 * Clase base para todos los Page Objects del proyecto.
 *
 * Extiende {@link PageObject} de Serenity BDD, que inicializa internamente
 * PageFactory y expone métodos de utilidad como waitFor, find, etc.
 *
 * Las subclases sólo necesitan declarar sus elementos con @FindBy y
 * sus métodos de acción; no es necesario inicializar PageFactory manualmente.
 */
public abstract class BasePage extends PageObject {

    /**
     * Verifica si la página actual está cargada comprobando el título del navegador.
     *
     * @param expectedTitle título esperado de la página
     * @return true si el título contiene el texto esperado
     */
    public boolean isPageLoaded(String expectedTitle) {
        return getDriver().getTitle().contains(expectedTitle);
    }
}

package com.sistema.tickets.pages;

import net.serenitybdd.core.pages.PageObject;
import net.serenitybdd.annotations.DefaultUrl;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

@DefaultUrl("http://localhost:3000/login")
public class LoginPage extends PageObject {

    @FindBy(id = "email") // Extraído de Login.tsx
    private WebElement inputEmail;

    @FindBy(id = "password")
    private WebElement inputPassword;

    @FindBy(css = "button.btn-primary")
    private WebElement btnIniciarSesion;

    public void ingresarCredenciales(String email, String pass) {
        inputEmail.sendKeys(email);
        inputPassword.sendKeys(pass);
    }

    public void clickEnIngresar() {
        btnIniciarSesion.click();
    }
}
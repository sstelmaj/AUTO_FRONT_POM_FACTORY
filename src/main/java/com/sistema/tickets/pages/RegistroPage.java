package com.sistema.tickets.pages;

import net.serenitybdd.core.pages.PageObject;
import net.serenitybdd.annotations.DefaultUrl;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

@DefaultUrl("http://localhost:3000/register")
public class RegistroPage extends PageObject {

    @FindBy(id = "username") // Extraído de Register.tsx
    private WebElement inputUsername;

    @FindBy(id = "email")
    private WebElement inputEmail;

    @FindBy(id = "password")
    private WebElement inputPassword;

    @FindBy(id = "confirmPassword")
    private WebElement inputConfirmPassword;

    @FindBy(css = "button.btn-primary")
    private WebElement btnCrearCuenta;

    public void completarRegistro(String usuario, String email, String pass) {
        inputUsername.sendKeys(usuario);
        inputEmail.sendKeys(email);
        inputPassword.sendKeys(pass);
        inputConfirmPassword.sendKeys(pass);
        btnCrearCuenta.click();
    }
}
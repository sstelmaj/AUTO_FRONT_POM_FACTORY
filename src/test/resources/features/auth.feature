@auth
Feature: Autenticacion de Usuario
  Como un nuevo usuario
  Quiero registrarme e iniciar sesion
  Para poder acceder a las funciones del sistema de tickets

  Scenario: Registro e inicio de sesion exitoso
    Given que el usuario se registra en el sistema
    And que el usuario inicia sesion con sus credenciales
    Then deberia ver el dashboard principal
@tickets
Feature: Gestion de Tickets
  Como un usuario autenticado
  Quiero reportar incidentes mediante tickets
  Para que el equipo tecnico pueda resolverlos

  Scenario: Creacion y eliminacion exitosa de un ticket
    Given que el usuario inicia sesion con sus credenciales
    When crea un nuevo ticket con titulo "Error en servidor" y descripcion "No carga la DB"
    Then el ticket deberia visualizarse en la lista de mis tickets
    And el usuario elimina el ticket con titulo "Error en servidor"
    Then el ticket ya no deberia aparecer en la lista
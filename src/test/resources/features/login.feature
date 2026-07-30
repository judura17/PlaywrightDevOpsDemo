Feature: Login OrangeHRM

  Scenario: Login exitoso

    Given El usuario abre OrangeHRM
    When Ingresa usuario y contraseña validos
    Then Visualiza el dashboard

@registro
Feature: Registro de clientes
  Como nuevo cliente de ParaBank
  Quiero registrarme
  Para acceder a mi cuenta bancaria

  @smoke
  Scenario: Registro exitoso de un cliente
    Given Ana está en la página principal de ParaBank
    When elige la opción de registrarse
    And completa el formulario con datos válidos
    Then ve el título de bienvenida
    And ve el mensaje de registro exitoso

  @validaciones
  Scenario Outline: Validar campos obligatorios del registro
    Given Ana está en la página principal de ParaBank
    When elige la opción de registrarse
    And completa el formulario con los siguientes datos:
      | nombre        | <nombre>        |
      | apellido      | Perez           |
      | direccion     | Av. Lima 123    |
      | ciudad        | Lima            |
      | estado        | Lima            |
      | codigoPostal  | 15001           |
      | telefono      | 987654321       |
      | ssn           | <ssn>           |
      | usuario       | <usuario>       |
      | clave         | clave123        |
      | confirmacion  | <confirmacion>  |
    Then ve el mensaje de error "<mensaje>"

    Examples:
      | nombre | ssn       | usuario       | confirmacion | mensaje                              |
      |        | 123456789 | alumno100001  | clave123     | First name is required.              |
      | Carlos |           | alumno100002  | clave123     | Social Security Number is required.  |
      | Carlos | 123456789 | alumno100003  | diferente    | Passwords did not match.             |

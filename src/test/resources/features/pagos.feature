
@pagos
Feature: Pago de servicios

  Background:
    Given que Ana es un cliente registrado en ParaBank

  @regresion
  Scenario Outline: Realizar un pago de servicios correctamente
    When realiza un pago a "<beneficiario>" por "<monto>" dólares desde su cuenta principal
    Then debería ver el título "Bill Payment Complete"
    And debería ver el mensaje de pago exitoso para "<beneficiario>" por "<monto>"

    Examples:
      | beneficiario | monto  |
      | Luz del Sur  | 120.50 |
      | Sedapal      | 45     |

  @validaciones
  Scenario: Validar que los números de cuenta no coincidan
    When intenta realizar un pago con números de cuenta diferentes
    Then debería ver el mensaje de error "The account numbers do not match."

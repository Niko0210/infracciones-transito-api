Feature: Procesar el pago de una multa

  Scenario: La multa no existe
    Given que no existe la multa con id 99
    When se procesa el pago de ka multa 99
    Then se rechaza el pago porque la multa no existe

  Scenario: La multa ya fue pagada
    Given que existe una multa con id 1 en estado PAGADA
    When se procesa el pago de la multa 1
    Then se rechaza el pago porque la multa ya fue pagada

    
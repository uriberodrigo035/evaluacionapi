@Test
Feature: Probando funcionalidad de orden

  Scenario Outline: Genero una nueva orden
    Given defino la URL "https://petstore.swagger.io/v2/"
    When envio una orden de compra con <petId> y <quantity>
    Then valido el codigo de respuesta sea <StatusCodeEsperado>
    And valido el cuerpo contiene el <status>, el <complete> y la <quantity> correcta
    Examples:
      | petId | quantity| StatusCodeEsperado|status|complete|
      | 1     |    1    | 200               |"placed"|"true" |
      | 2     |    2    | 200               |"placed"|"true"|
      | 3     |    3    | 200               |"placed"|"true"|
      | 4     |    4    | 200               |"placed"|"true"|
      | 5     |    5    | 200               |"placed"|"true"|
      | 6     |    6    | 200               |"placed"|"true"|


  Scenario Outline: Consultar orden por ID
    Given defino la URL "https://petstore.swagger.io/v2/"
    When consulto la orden de ID <orderId>
    Then valido el codigo de respuesta sea <StatusCodeEsperado>
    And valido en el cuerpo de la orden que quantity no sea 0
    Examples:
    | orderId | StatusCodeEsperado|
    | 1         | 200               |
    | 2         | 200               |
    | 3         | 200               |
    | 4         | 200               |
    | 5         | 200               |
    | 6        | 200                |
    | 7        | 200                |


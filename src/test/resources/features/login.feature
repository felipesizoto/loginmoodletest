Feature: Login na plataforma Moodle

  Scenario Outline: Validar login com diferentes combinações de usuário e senha

    Given que o usuário acessa a página de login
    When ele informa o usuario "<usuario>" e senha "<senha>"
    And clica no botão de login
    Then o sistema deve exibir "<resultado>"

    Examples:
      | usuario   | senha     | resultado              |
      | professor | moodle25  | usuario invalido       |
      | teacher   | 123456    | senha invalida         |
      | teacher   | moodle25  | login realizado        |
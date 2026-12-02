Feature: Registration

  Scenario Outline: Successful registration
    Given Pepito wants to sing up in the application
    When Pepito sends the requiered information to sing up
    | <name> | <last name> | <age> | <email> | <country> |
    Then Pepito should have a new account created

    Examples:
      | name  | last name | age | email                 | country  |
      | jesus | nieves    |  29 | mail@mail.com         | Colombia |
      | Goku  | Kakaroto  |  39 | mailKakaroto@mail.com | Colombia |

  Scenario: Missing required fields for registration
    Given Pepito wants to sing up in the application
    When Pepito does not send the required information
    Then Pepito should be told all fields are required

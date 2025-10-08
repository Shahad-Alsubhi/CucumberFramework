Feature: Character Validation

  @CharacterValidation
  Scenario:
    Given user navigate to "https://testpages.eviltester.com/styled/apps/7charval/simple7charvalidation.html"
    Then user enters a value and verify result
      | input12    |Valid Value|
      | ABC123*  |Valid Value|
      | a1B2c3D  |Valid Value|
      | 9999*dd  |Valid Value|
      | Zz0*Yy1  |Valid Value|
      | 1234567  |Valid Value|
      | ABC12     | Invalid Value|
      | ABsC12345  |Invalid Value|
      | ABC!23*   | Invalid Value|
      | abc?123   | Invalid Value|
      | 123*AB   | Invalid Value|
    Then user closes driver
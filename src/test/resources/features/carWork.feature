Feature: Let car work

  @carWork
  Scenario: Let work with required fields
    Given User launches Chrome browser
    When User opens iLCarro HomePage
    And User clicks on Login link
    And User enters valid data
    And User clicks on Yalla button
   Then User verifies Success message is displayed

    And User button Ok click
    And User click on Let car work link
    And User select City
    And User type car details Make
    And User type car details Model
    And User type car details Year
    And User type car details Fuel
    And User select Seats
    And User type car details Car class
    And User type car details Car registration number
    And User type car details Price
    Then User clicks on Submit button
    And User quites browser



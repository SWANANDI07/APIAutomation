Feature: Hotel Booking form validation

  Background: 
    Given Open TicketBooking Form on browser

  @smoke
  Scenario: Submit form with all valid inputs
    Given User filled all the data in from
      | Mumbai       |
      | Pune         |
      | Andheri East |
      | Swargate     |
      | 32/07/2025   |
      | 06.00AM      |
      | AC Seater    |
      | Rahul        |
      |   9087654321 |
      | male         |
      | India        |
      | City Center  |
    When User should click on submit
    Then User should see details

	@smoke
  Scenario: Submit form with all invalid number
    Given User filled all the data in from except number should be less than ten
      | Mumbai       |
      | Pune         |
      | Andheri East |
      | Swargate     |
      | 32/07/2025   |
      | 06.00AM      |
      | AC Seater    |
      | Rahul        |
      |          123 |
      | male         |
      | India        |
      | City Center  |
    When User should click on submit
    Then User should not see details and see one error message
    
     Scenario: Enter alphabets in phone number
    Given User filled all the data in from except number should be less than ten
      | Mumbai       |
      | Pune         |
      | Andheri East |
      | Swargate     |
      | 32/07/2025   |
      | 06.00AM      |
      | AC Seater    |
      | Rahul        |
      |    abc123    |
      | male         |
      | India        |
      | City Center  |
    When User should click on submit
    Then User should not see details and see one error message
    
     Scenario: Validate the date field in the form
    Given User filled all the data in from
      | Mumbai       |
      | Pune         |
      | Andheri East |
      | Swargate     |
      | 32/07/2025   |
      | 06.00AM      |
      | AC Seater    |
      | Rahul        |
      | 9087654322   |
      | male         |
      | India        |
      | City Center  |
    When User should click on submit
    Then User should see details
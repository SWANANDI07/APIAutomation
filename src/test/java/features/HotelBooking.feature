Feature: Hotel Booking form validation

  Background: 
    Given Open HotelBooking Form on browser

  Scenario: Validate required full name
    Given User filled all the data
    When User should not enter the first name and click on submit
    Then User should see error message that  firstname is required

  Scenario: Validate required email
    Given User filled all the data  except email
    When User click on submit
    Then User should see error message that  email is required

  Scenario: Validate Mobile Number field
    Given The user fills all fields except Mobile Number
    When User click on submit
    Then The user should see an error message "Please enter your phone number."

  Scenario: Validate working of form
    Given User should be on the hotelbooking form
    When User enters all details correctly
      | rahul                       |
      | Sharma                      |
      | rahul.sharma@email.com      |
      | 9876543210                  |
      | Single Room                 |
      | 1                           |
      | 10-08-2025                  |
      | 12-08-2025                  |
      | YES                         |
      | Excellent                   |
      | City Center                 |
      | Need early check-in.        |
    Then User should see the details below

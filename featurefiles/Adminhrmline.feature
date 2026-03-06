#Author: your name

@tag
Feature: Admin Login
  I want to use this template to check the Admin  Login

  @tag1
  Scenario: check User Login with valid inputs 
    Given i open browser with url "https://opensource-demo.orangehrmlive.com"
    Then i should see login page
    When i enter username as "Admin"
    And i enter password as "admin123"
    And i click login
    Then i should see admin page
    When i click logout
    When i close browser
#Author: Aishwarya
Feature: CRUD operations on Ninja HRM Project Module

  Scenario: Create a new project
    Given Base URI is set for Ninja HRM
    When I send POST request to create project with name "Automation_Project_01"
    Then the Ninja status code should be 201

  Scenario: Get details of the created project
    When I send GET request for the created project
    Then the Ninja status code should be 200
    And the project name should be "Automation_Project_01"

  Scenario: Update the status of the project
    When I update the project status to "Completed"
    Then the Ninja status code should be 200

  Scenario: Delete the project from the system
    When I send DELETE request for the project
    Then the Ninja status code should be 204
#Author Aishwarya 
Feature: CRUD opeartions on petstore
Scenario: Get a petId
Given Base URI is set
When I send POST request with name scooby
Then response status should be 200

Scenario: Get pet details
Given Base URI is set
When I send GET request for created pet
Then response status should be 200

Scenario: Update pet details 
Given Base URI is set
When I send PUT request for created pet
Then response status should be 200

Scenario: Delete pet details

Given Base URI is set
When I send DELETE request for created pet
Then response status should be 200

Feature: POST operation on ninjaTask

Scenario Outline: Creating Project

Given Base URI is set for NinjaTask 
When User creates project with "<createdBy>" "<projectName>" "<status>" "<teamSize>" 
Then response status should be 201 for NinjaTask

Examples:
  |createdBy|projectName|status    |teamSize|
  |arun     |Arun513    |Created   |0       |
  |Varun    |Varun513   |Completed |0       |
  |Rohit    |Rohit118   |Created   |0       |
  |Anil     |Anil191    |Completed |0       |
  |Praveen  |Praveen611 |Completed |0       |
  
  
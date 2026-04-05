#Author aarthi

@multi
Feature:CRUD ops on multiple data table

Background:
Given Base URI is set for multiple data table

Scenario:Creating project with data table multiple data

 When I send POST request with project details
    | createdBy |  projectName | status |teamSize  |
    | Stickhero  | Arunn32      | Created | 0    |
    | Stickhero  | Proj1113      | Completed | 0    |
    | Stickhero  | Proj12233       | Created | 0    |
    | Stickhero  | Proj13342      | Completed | 0    |
  Then response status code should be 201 for data multi
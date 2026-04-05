Feature: CRUD operations on FakeRestApi

Background:
Given Base URI is set for FakeRestApi
When I send POST request with body
Then response status should be 200 for fakeApi

Scenario: fetching the id
When I send GET request for created bookId
Then response status should be 200 for fakeApi

Scenario: updating the book id
When I send PUT request for created bookId
Then response status should be 200 for fakeApi

Scenario: deleting the book id
When I send DELETE request for created bookId
Then response status should be 200 for fakeApi
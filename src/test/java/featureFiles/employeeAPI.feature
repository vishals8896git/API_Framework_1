@EmployeeAPI
Feature: Test Empolyee E2E Restful APIs

Background:
Given Set Base URI

Scenario:Create new Employee entity using POST request
Given get request specification object
Then User set "/employees" base path
And User add "Content-Type" and "application/json" header
And User add employee POST request payload
And User select POST request
And Get validatable response object
And Verify status code should be 201
And Verify status line should be "201 Created"
And Verify response time to be below 4000 millseconds
And Verify first name should not be null
And Verify email contains "gmail" value 
And Verify mobile number should be present
And Verify "Content-Type" and "application/json" key present
And Get employee id from response payload
And Generate response logs

Scenario: Get Employee entity using GET request
Given get request specification object
Then User set "/employees" base path
And User add path parameter
And User select GET request
And Get validatable response object
And Verify status code should be 200
And Verify status line should be "200 OK"
And Verify response time to be below 4000 millseconds
And Verify first name should not be null
And Verify email contains "gmail" value 
And Verify mobile number should be present
And Verify "Content-Type" and "application/json" key present
And Generate response logs

Scenario: Update Employee entity using PUT request
Given get request specification object
Then User set "/employees" base path
And User add path parameter
And User add employee PUT request payload
And User select PUT request
And Get validatable response object
And Verify status code should be 200
And Verify status line should be "200 OK"
And Verify response time to be below 4000 millseconds
And Verify first name should not be null
And Verify email contains "gmail" value 
And Verify mobile number should be present
And Verify "Content-Type" and "application/json" key present
And Generate response logs

Scenario: Get updated entity using GET request
Given get request specification object
Then User set "/employees" base path
And User add path parameter
And User select GET request
And Get validatable response object
And Verify status code should be 200
And Verify status line should be "200 OK"
And Verify response time to be below 4000 millseconds
And Verify email contains "gmail" value 
And Verify mobile number should be present
And Verify "Content-Type" and "application/json" key present
And Generate response logs

Scenario: Update Patial enetity suing PATCH request
Given get request specification object
Then User set "/employees" base path
And User add path parameter
And User add employee PATCH request payload
And User select PATCH request
And Get validatable response object
And Verify status code should be 200
And Verify status line should be "200 OK"
And Verify response time to be below 4000 millseconds
And Verify email contains "gmail" value 
And Verify mobile number should be present
And Verify "Content-Type" and "application/json" key present
And Generate response logs

Scenario: Get updated entity using PATCH request
Given get request specification object
Then User set "/employees" base path
And User add path parameter
And User select GET request
And Get validatable response object
And Verify status code should be 200
And Verify status line should be "200 OK"
And Verify response time to be below 4000 millseconds
And Verify email contains "gmail" value 
And Verify mobile number should be present
And Verify "Content-Type" and "application/json" key present
And Generate response logs

Scenario: Delete entity using delete request
Given get request specification object
Then User set "/employees" base path
And User add path parameter
And User select DELETE request
And Get validatable response object
And Verify status code should be 204
And Verify status line should be "204 No Content"
And Verify response time to be below 4000 millseconds
And Verify email contains "gmail" value 
And Verify mobile number should be present
And Verify "Content-Type" and "application/json" key present
And Generate response logs

Scenario: Get deleted entity using DELETE request
Given get request specification object
Then User set "/employees" base path
And User add path parameter
And User select GET request
And Get validatable response object
And Verify status code should be 404
And Verify status line should be "404 Not Found"
And Verify response time to be below 4000 millseconds
And Generate response logs
## Title-Policy Proposal API

Built a backend api for insurance policy proposal which takes care of creation of customer information and creation of 
proposal with business validation rules applied according to the assignment.

## Technologies used  
java 25  
spring boot 4.1.0  
Java collections for storing data  


## Mandatory API endpoints

METHOD|ENDPOINTS|DESCRIPTION
GET|/api/reference-master/{category}|reference fixed data  

POST|/api/customers|Create a new customer  

|GET|/api/customers|List all customers that we created   

|GET|/api/customers/{id}|this api to get customers according to id  

|PUT|/api/customers|Update customer information  

|POST|/api/proposals|Create a new policy proposal where status wil be pending  

|GET|/api/proposals/{id}|Get specific proposal details  

|POST|/api/proposals/{id}/submit |Submit proposal and generate policy and status will be submitted  

|GET|/api/proposals/audits |List all records of audit when submitted and pending with time stamp.    

## Additional Api Endpoint added
GET|/api/proposals/audits/{id}|Display audit record based on proposalid

## Sample Payloads

### Create a Customer
se this payload for `POST /api/customers`:

Use this payload for `POST /api/customers`:

```json
{
  "name": "John Doe",
  "age": 30,
  "pan": "ABCDE1234F"
}
```  


## For Executing  

Install Java 25  

Install ide and open this project folder go to src/main/java/com/example/policy/DemoApplication and run it.  
Install Postman for checking the API endpoints.

## For Executing test cases
open the test/java/com.example.policy/service execute the file in ide two calsses are there CuatomerServiceTest and ProposalServiceTest  
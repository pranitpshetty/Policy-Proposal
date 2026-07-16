

## ARCHITECTURE
Layered Architecture  
Controller,Service,Repository are kept seperate for ease of code evaluation    
Controller Layer responsible for Handles API requests   
Service Layer responsible for Contains logic for business validation  
Repository Layer responsible for Manages thread-safe in-memory data storage as said in assignment by implementing concurrent hash    

## Execution
Data Storage as per requirements, `ConcurrentHashMap` was used for thread-safe in-memory storage  
Business Validation  (Age 18-65, PAN check etc) are centralized in the Service layer  
Exception Handling implemented a `GlobalExceptionHandler` using `@RestControllerAdvice` to decouple error management from business logic.  
## Assumptions
Customer Ids, Proposal IDs and AuditRecord id are unique.  
Reference Master data (Policy Terms, Frequencies) is constant for reference.  


## Trade-offs
For these projects databases are better but according to assignment requirement ,used java collections concurrent hash map for thread safe execution .
  
## Testing Strategy
wrote junit test cases for validating business rules and flow logic
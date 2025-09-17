@tag
Feature: Error validating
   I want to use this template for my feature file
   
   Background:
   Given I landed on Ecommerce Page
     
    @ErrorVal
    Scenario Outline: Positive Test of Submitting the order
      Given Logged in with username <name> and password <password>
      Then "Incorrect email or password." message is displayed
      
      Examples:
        | name                 | password      |
        | john2025@gmail.com   |   William@1   | 
        
 




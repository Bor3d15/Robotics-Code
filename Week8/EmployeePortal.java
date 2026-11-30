package Week8;

public class EmployeePortal {

    public static void main(String[] args) {
        // Employee calls the static block
        System.out.println("Current Company: " + Employee.getCompanyName());
        System.out.println();

        System.out.println("--- StringBuilder Demo ---");

        // StringBuilder
        StringBuilder log = new StringBuilder();
        log.append("System Start"); 
        log.append(" -> ");
        log.append("User Logged In");
        System.out.println("Log Message: " + log.toString());
        System.out.println(); 

        System.out.println("--- Encapsulation Demo ---");

        // Create a object to fill in the variables
        Employee emp = new Employee("7J09", 475000); // emp short for Employee

        // Calls the getters from the other file
        System.out.println("Employee ID: " + emp.getID());
        System.out.println("Employee Salary: " + emp.getSalary());
        
    }
    
}

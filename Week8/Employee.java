package Week8;

public class Employee {
    // Static Variables 
    private static String companyName; 

    // Instance fields 
    private String ID;
    private double salary; // 475k 

    // Static Block this will run when the class loads
    static {
        companyName = "Grimshark";
        System.out.println("Class loaded! Company: " + companyName);
    }   

    // Employee Constructor
    public Employee( String ID, double salary) {
        this.ID = ID;
        this.salary = salary;
    }  

    // Getters 
    public static String getCompanyName() {
        return companyName; 
    }

    public String getID() { 
        return ID; 
    }

    public double getSalary() {
        return salary; 
    } 

    // Setters 
    public void setID(String ID) {
        this.ID = ID; 

    }
    
    public void setSalary(double salary) {
        this.salary = salary;
    }

}

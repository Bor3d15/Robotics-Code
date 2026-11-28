package Week7;

public class Student {
    private String name;
    private int age; 
    private int[] grades; 

    public Student(String name, int age, int[] grades) {
        this.name = name; 
        this.age = age; 
        this.grades = grades;
    } 
    // Getters
    public String getName() {
        return this.name;
    }

    public int getAge() {
        return this.age;
    }

    public int[] getGrades() {
        return this.grades; 
    }

    // Setters 
    public void setName(String name) {
        this.name = name; 
    }

    public void setAge(int age) {
        this.age = age;
    }

    public void setGrades(int[] grades) {
        this.grades = grades;
    }
    
    
}

package Week7;

public class GradeTracker {
    public static void main(String[] args) {
        // Arrays for grades
        int grades[][] = { {78, 92, 84}, {81, 85}, {94, 97, 95, 83}}; // Grades array
        
        String[] firstNames = {"Micah", "Katie", "Dylan"}; // Student Names


        //Objects
        Student student1 = new Student(firstNames[0], 23, grades[0]); // Micah
        Student student2 = new Student(firstNames[1], 20, grades[1]); // Katie
        Student student3 = new Student(firstNames[2], 19, grades[2]); // Dylan

        // Student Arrays
        Student[] students = {student1, student2, student3};

        // For loop
        for (Student s : students) {
            // Modification method converts the names to uppercase
            s.setName(s.getName().toUpperCase());

            System.out.println("Student: " + s.getName() + ", Age: " + s.getAge());
            System.out.print("Scores: ");
            for (int score : s.getGrades()) {
                System.out.print(score + " ");
            }
            System.out.println();
            System.out.println();
        }
    }
}

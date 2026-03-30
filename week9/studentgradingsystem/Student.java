package week9.studentgradingsystem;
// Student.java
public class Student {
    private String studentId;
    private String name;
    private int[] marks; // array of 5 subjects

    public Student(String studentId, String name, int[] marks) {
        this.studentId = studentId;
        this.name = name;
        this.marks = marks;
    }

    // Getter methods
    public String getStudentId() { return studentId; }
    public String getName() { return name; }

    // Calculate total marks
    public int calculateTotal() {
        int total = 0;
        for(int mark : marks) {
            total += mark;
        }
        return total;
    }

    // Calculate average marks
    public double calculateAverage() {
        return calculateTotal() / (double)marks.length;
    }

    // Find grade
    public char findGrade() {
        double avg = calculateAverage();
        if(avg >= 80) return 'A';
        else if(avg >= 60) return 'B';
        else if(avg >= 50) return 'C';
        else return 'F';
    }

    // Display student report
    public void displayStudentReport() {
        System.out.println("ID: " + studentId);
        System.out.println("Name: " + name);
        System.out.println("Total Marks: " + calculateTotal());
        System.out.println("Average Marks: " + calculateAverage());
        System.out.println("Grade: " + findGrade());
        System.out.println("----------------------");
    }
}
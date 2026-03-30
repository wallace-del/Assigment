package week9.studentgradingsystem;
// StudentMain.java
public class StudentMain {
    public static void main(String[] args) {
        Student s1 = new Student("S001", "Alice", new int[]{85, 78, 90, 88, 76});
        Student s2 = new Student("S002", "Bob", new int[]{65, 70, 60, 58, 62});
        Student s3 = new Student("S003", "Charlie", new int[]{45, 55, 50, 48, 52});

        Student[] students = {s1, s2, s3};

        // Display reports
        for(Student s : students) {
            s.displayStudentReport();
        }

        // Find student with highest average
        Student topStudent = students[0];
        for(Student s : students) {
            if(s.calculateAverage() > topStudent.calculateAverage()) {
                topStudent = s;
            }
        }

        System.out.println("Top Student: " + topStudent.getName() + " with Average: " + topStudent.calculateAverage());
    }
}
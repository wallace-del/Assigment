package week9.hospitalpatientmanagment;
// Patient.java
public class Patient {
    private String patientId;
    private String name;
    private int age;
    private String diagnosis;
    private boolean admitted;

    public Patient(String patientId, String name, int age, String diagnosis) {
        this.patientId = patientId;
        this.name = name;
        this.age = age;
        this.diagnosis = diagnosis;
        this.admitted = false;
    }

    // Getters
    public String getPatientId() { return patientId; }
    public boolean isAdmitted() { return admitted; }

    public void admit() {
        admitted = true;
        System.out.println(name + " has been admitted.");
    }

    public void discharge() {
        admitted = false;
        System.out.println(name + " has been discharged.");
    }

    public void updateDiagnosis(String newDiagnosis) {
        diagnosis = newDiagnosis;
        System.out.println(name + "'s diagnosis updated to: " + diagnosis);
    }

    public void displayPatientInfo() {
        System.out.println("ID: " + patientId + ", Name: " + name + ", Age: " + age + ", Diagnosis: " + diagnosis + ", Admitted: " + admitted);
    }
}
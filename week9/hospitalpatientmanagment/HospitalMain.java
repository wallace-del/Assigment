package week9.hospitalpatientmanagment;
// HospitalMain.java
public class HospitalMain {
    public static void main(String[] args) {
        Patient p1 = new Patient("PT001", "Alice", 30, "Flu");
        Patient p2 = new Patient("PT002", "Bob", 45, "Fracture");
        Patient p3 = new Patient("PT003", "Charlie", 50, "Diabetes");
        Patient p4 = new Patient("PT004", "Diana", 25, "Allergy");

        HospitalWard ward = new HospitalWard();

        // Admit 3 patients
        ward.admitPatient(p1);
        ward.admitPatient(p2);
        ward.admitPatient(p3);

        // Discharge one and update diagnosis of another
        ward.dischargePatient("PT002");
        Patient patient = ward.findPatient("PT003");
        if(patient != null) {
            patient.updateDiagnosis("High Blood Sugar");
        }

        // Display all currently admitted patients
        ward.listAdmittedPatients();
    }
}
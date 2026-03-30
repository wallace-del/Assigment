package week9.hospitalpatientmanagment;
// HospitalWard.java
public class HospitalWard {
    private Patient[] patients;
    private int count;

    public HospitalWard() {
        patients = new Patient[20];
        count = 0;
    }

    public void admitPatient(Patient p) {
        if(count < 20) {
            patients[count++] = p;
            p.admit();
        } else {
            System.out.println("Ward full.");
        }
    }

    public void dischargePatient(String patientId) {
        for(int i = 0; i < count; i++) {
            if(patients[i].getPatientId().equals(patientId) && patients[i].isAdmitted()) {
                patients[i].discharge();
                return;
            }
        }
        System.out.println("Patient not found or not admitted.");
    }

    public void listAdmittedPatients() {
        System.out.println("Currently Admitted Patients:");
        for(int i = 0; i < count; i++) {
            if(patients[i].isAdmitted()) {
                patients[i].displayPatientInfo();
            }
        }
    }

    public Patient findPatient(String patientId) {
        for(int i = 0; i < count; i++) {
            if(patients[i].getPatientId().equals(patientId)) {
                return patients[i];
            }
        }
        return null;
    }
}
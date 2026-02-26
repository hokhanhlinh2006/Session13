import java.util.ArrayList;

public class PatientManager {

    private ArrayList<Patient> patientList = new ArrayList<>();

    public void addPatient(Patient patient) {
        patientList.add(patient);
        System.out.println("Added successfully!");
    }

    public void removePatient(int patientId) {
        for (Patient p : patientList) {
            if (p.getId() == patientId) {
                patientList.remove(p);
                System.out.println("Deleted successfully!");
                return;
            }
        }
        System.out.println("Patient not found!");
    }

    public void updatePatient(int patientId, String name, int age, String disease) {
        for (Patient p : patientList) {
            if (p.getId() == patientId) {
                p.setName(name);
                p.setAge(age);
                p.setDisease(disease);
                System.out.println("Updated successfully!");
                return;
            }
        }
        System.out.println("Patient not found!");
    }

    public void searchPatientByName(String name) {
        boolean found = false;
        for (Patient p : patientList) {
            if (p.getName().equalsIgnoreCase(name)) {
                System.out.println(p);
                found = true;
            }
        }
        if (!found) {
            System.out.println("Patient not found!");
        }
    }

    public void displayPatients() {
        if (patientList.isEmpty()) {
            System.out.println("No patients in the system.");
        } else {
            for (Patient p : patientList) {
                System.out.println(p);
            }
        }
    }
}
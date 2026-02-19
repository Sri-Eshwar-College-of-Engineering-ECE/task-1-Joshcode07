package Portal;
import java.util.ArrayList;

public class PatientService {

    private ArrayList<String> records = new ArrayList<>();

    public void addRecord(Patient p, Hospital h) {
        String record = "Patient Name: " + p.getName() +
                "\nDisease: " + p.getDisease() +
                "\nPatient Address: " + p.getAddress() +
                "\nHospital Name: " + h.getHospitalName() +
                "\nHospital Address: " + h.getHospitalAddress() +
                "\nPincode: " + h.getPincode() +
                "\n-----------------------------";

        records.add(record);
    }

    public void displayRecords() {
        if (records.isEmpty()) {
            System.out.println("No records available.");
        } else {
            for (String record : records) {
                System.out.println(record);
            }
        }
    }
}

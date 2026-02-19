package Portal;
public class Main {
    public static void main(String[] args) {

        Patient patient = new Patient(
                "Varshini",
                "Fever",
                "12, Gandhi Street, COIMBATORE"
        );

        Hospital hospital = new Hospital(
                "City Care Hospital",
                "45, Main Road, COIMBATORE",
                "607303"
        );

        PatientService service = new PatientService();
        service.addRecord(patient, hospital);
        service.displayRecords();
    }
}

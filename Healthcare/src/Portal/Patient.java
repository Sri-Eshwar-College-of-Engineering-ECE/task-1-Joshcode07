package Portal;
public class Patient {
    private String name;
    private String disease;
    private String address;

    public Patient(String name, String disease, String address) {
        this.name = name;
        this.disease = disease;
        this.address = address;
    }

    public String getName() {
        return name;
    }

    public String getDisease() {
        return disease;
    }

    public String getAddress() {
        return address;
    }
}

package Portal;

public class Hospital {
    private String hosName;
    private String hosAddress;
    private String pincode;

    public Hospital(String hosName, String hosAddress, String pincode) {
        this.hosName = hosName;
        this.hosAddress = hosAddress;
        this.pincode = pincode;
    }

    public String getHospitalName() {
        return hosName;
    }

    public String getHospitalAddress() {
        return hosAddress;
    }

    public String getPincode() {
        return pincode;
    }
}

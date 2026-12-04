public class Address {
    private int streetNo;
    private String street;
    private String city;
    private Province province;
    private String postalCode;

    public enum Province {
        AB, BC, PE, MB, NB, NS, ON, QC, SK, NL
    }
}

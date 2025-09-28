package patterns.structural.adapter;

// Imagine this is a legacy GPS library we cannot change
public class LegacyGPS {
    public String getLatDMS() {
        return "12 34 56 N"; // degrees minutes seconds
    }

    public String getLongDMS() {
        return "77 12 30 E";
    }
}

package patterns.structural.adapter;

public class GPSAdapter implements GeoLocation {
    private final LegacyGPS legacy;

    public GPSAdapter(LegacyGPS legacy) {
        this.legacy = legacy;
    }

    @Override
    public double[] getDecimalCoords() {
        double lat = convertDMSToDecimal(legacy.getLatDMS());
        double lon = convertDMSToDecimal(legacy.getLongDMS());
        return new double[]{lat, lon};
    }

    // Helper: convert "12 34 56 N" -> 12 + 34/60 + 56/3600
    private double convertDMSToDecimal(String dms) {
        String[] parts = dms.split(" ");
        int deg = Integer.parseInt(parts[0]);
        int min = Integer.parseInt(parts[1]);
        int sec = Integer.parseInt(parts[2]);
        String dir = parts[3];

        double decimal = deg + min / 60.0 + sec / 3600.0;

        // South and West are negative
        if (dir.equals("S") || dir.equals("W")) {
            decimal = -decimal;
        }
        return decimal;
    }
}

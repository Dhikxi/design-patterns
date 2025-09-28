package patterns.structural.adapter;

public class AdapterDemo {
    public static void main(String[] args) {
        LegacyGPS oldGps = new LegacyGPS();
        GeoLocation modernGps = new GPSAdapter(oldGps);

        double[] coords = modernGps.getDecimalCoords();
        System.out.println("Latitude: " + coords[0]);
        System.out.println("Longitude: " + coords[1]);
    }
}

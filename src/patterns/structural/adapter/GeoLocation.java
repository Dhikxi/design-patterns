package patterns.structural.adapter;

// Our modern app expects decimal coordinates, not DMS
public interface GeoLocation {
    double[] getDecimalCoords(); // returns [latitude, longitude]
}

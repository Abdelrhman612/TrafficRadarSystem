package models;

public class VehicleObservation {
    public String plate;
    public String type; 
    public double speed;
    public boolean hasSeatbelt;

    public VehicleObservation(String plate, String type, double speed, boolean hasSeatbelt) {
        this.plate = plate;
        this.type = type;
        this.speed = speed;
        this.hasSeatbelt = hasSeatbelt;
    }
}
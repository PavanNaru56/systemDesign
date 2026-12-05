package ParkingLot;

public class Vehicle {

    private String id;
    private VehicleType vehicleType;

    Vehicle(String id, VehicleType vehicleType) {
        this.id = id;
        this.vehicleType = vehicleType;
    }

    public String getId() {
        return id;
    }

    public VehicleType getVehicleType() {
        return vehicleType;
    }
}

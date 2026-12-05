package ParkingLot;

public abstract class ParkingSpot {



    private String parkingId;
    private ParkingSpotType parkingSpotType;
    private boolean occupied;
    private Vehicle vehicle;

    ParkingSpot(String parkingId, ParkingSpotType parkingSpotType) {

        this.parkingId = parkingId;
        this.parkingSpotType = parkingSpotType;

    }

    public String getParkingId() {
        return parkingId;
    }

    public ParkingSpotType getParkingSpotType() {
        return parkingSpotType;
    }

    public boolean isAvailable() {
        return !this.occupied;
    }

    public void parkVehicle(Vehicle vehicle) {

        if(!isAvailable()) {
            throw new RuntimeException("Spot is not available");
        }

        if(!canFitVehicle(vehicle)) {
            throw new RuntimeException("Vehicle is not available");
        }

        this.vehicle = vehicle;
        this.occupied = true;
    }

    public void removeVehicle() {
        this.vehicle = null;
        this.occupied = false;
    }

    public abstract boolean canFitVehicle(Vehicle vehicle);










}

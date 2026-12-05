package ParkingLot;

public class CompactSpot extends ParkingSpot{

    CompactSpot(String id){
        super(id, ParkingSpotType.COMPACT);
    }

    @Override
    public boolean canFitVehicle(Vehicle vehicle){
        return vehicle.getVehicleType() == VehicleType.CAR;
    }
}

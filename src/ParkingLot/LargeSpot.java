package ParkingLot;

public class LargeSpot extends ParkingSpot {

    LargeSpot(String id){
        super(id, ParkingSpotType.LARGE);
    }


    @Override
    public boolean canFitVehicle(Vehicle vehicle){

        return vehicle.getVehicleType() == VehicleType.TRUCK;

    }
}

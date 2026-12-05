package ParkingLot;

public class BikeSpot extends ParkingSpot {

    BikeSpot(String id){
        super(id, ParkingSpotType.BIKE);
    }


    @Override
    public boolean canFitVehicle(Vehicle vehicle){

        return vehicle.getVehicleType() == VehicleType.BIKE;

    }
}

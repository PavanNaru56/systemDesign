package ParkingLot;

import java.util.List;

public class Floor {

    private String id;
    private List<ParkingSpot> parkingSpots;

    Floor(String id, List<ParkingSpot> parkingSpots){
        this.id = id;
        this.parkingSpots = parkingSpots;
    }

    public ParkingSpot findAvailableSpot(Vehicle vehicle){
        for(ParkingSpot spot : parkingSpots){

            if(spot.isAvailable() && spot.canFitVehicle(vehicle)){
                return spot;
            }
        }

        return null;
    }
}

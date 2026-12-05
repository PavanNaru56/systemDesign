package ParkingLot;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ParkingLot {

    private String id;
    private Vehicle vehicle;
    private Map<String, Ticket> activeTickets;
    private int ticketCounter;
    private List<Floor> floors;

    ParkingLot(List<Floor> floors, String id){
        this.floors = floors;
        this.id = id;
        this.activeTickets = new HashMap<>();
        this.ticketCounter = 1;
    }

    public Ticket parkVehicle(Vehicle vehicle){

        for(Floor floor : floors){

            ParkingSpot spot = floor.findAvailableSpot(vehicle);

            if(spot != null){
                spot.parkVehicle(vehicle);

                Ticket ticket = new Ticket(
                        "TXT" + this.ticketCounter,
                        vehicle,
                        spot,
                        floor
                );

                activeTickets.put(ticket.getTicketId(), ticket);
                ticketCounter++;
                return ticket;

            }



        }

        throw new RuntimeException("Parking Lot is full");
    }

    public Ticket unParkVehicle(String ticketId){

        Ticket ticket = activeTickets.get(ticketId);

        if(ticket == null){
            throw new RuntimeException("No ticket found with id " + ticketId);
        }

        ticket.setExitTime();

        ParkingSpot spot = ticket.getParkingSpot();

        spot.removeVehicle();

        activeTickets.remove(ticketId);

        return ticket;
    }
}

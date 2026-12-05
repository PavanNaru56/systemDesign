package ParkingLot;

import java.time.LocalDateTime;

public class Ticket {

    private String ticketId;
    private LocalDateTime entryTime;
    private LocalDateTime exitTime;
    private Floor parkingFloor;
    private ParkingSpot parkingSpot;
    private Vehicle vehicle;

    Ticket(String ticketId, Vehicle vehicle, ParkingSpot parkingSpot, Floor parkingFloor) {
        this.ticketId = ticketId;
        this.vehicle = vehicle;
        this.parkingSpot = parkingSpot;
        this.parkingFloor = parkingFloor;
        this.entryTime = LocalDateTime.now();
        this.exitTime = null;
    }

    public String getTicketId() {
        return ticketId;
    }

    public LocalDateTime getEntryTime() {
        return entryTime;
    }

    public LocalDateTime getExitTime() {
        return exitTime;
    }

    public Floor getParkingFloor() {
        return parkingFloor;
    }

    public ParkingSpot getParkingSpot() {
        return parkingSpot;
    }

    public Vehicle getVehicle() {
        return vehicle;
    }

    public void setExitTime() {
        this.exitTime = LocalDateTime.now();
    }
}

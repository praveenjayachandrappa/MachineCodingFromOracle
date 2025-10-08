package parkinglot;

public class Ticket {

    private static int counter=1;
    private int ticketId;

    private Vehicle vehicle;

    private ParkingSlot parkingSlot;

    private long startTime;

    public Ticket(Vehicle vehicle, ParkingSlot parkingSlot) {
        this.ticketId = counter++;
        this.vehicle = vehicle;
        this.parkingSlot = parkingSlot;
        startTime=System.currentTimeMillis();
    }

    public int getTicketId() {
        return ticketId;
    }

    public Vehicle getVehicle() {
        return vehicle;
    }

    public ParkingSlot getParkingSlot() {
        return parkingSlot;
    }

    public long getStartTime() {
        return startTime;
    }
}

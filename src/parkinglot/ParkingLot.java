package parkinglot;

import java.util.ArrayList;
import java.util.List;

public class ParkingLot {

    private List<ParkingFloor> parkingFloors;


    public ParkingLot(int numFloors,int carSlots,int bikeSlots,int truckSlots){

        parkingFloors=new ArrayList<>();

        for (int i = 0; i <numFloors ; i++) {
            parkingFloors.add(new ParkingFloor(i+1,carSlots,bikeSlots,truckSlots));
        }

    }


    public Ticket parkVehicle(Vehicle vehicle){


        for (ParkingFloor parkingFloor : parkingFloors) {

            ParkingSlot slot = parkingFloor.getFreeSlot(vehicle);
            if(slot != null){
                slot.park(vehicle);
                Ticket ticket=new Ticket(vehicle,slot);
                return ticket;
            }
        }
        System.out.println("No free slot available for " + vehicle.getVehicleType());
        return null;
    }

    public void unParkVehicle(Ticket ticket){

        ParkingSlot parkingSlot = ticket.getParkingSlot();

        parkingSlot.unPark(ticket.getVehicle());


        long duration=(System.currentTimeMillis() - ticket.getStartTime())/1000;

        int fee = (int) (duration * 10); // ₹10/sec for simplicity
        System.out.println("Vehicle " + ticket.getVehicle().getRegNumber() +
                " unparked. Fee: " + fee);
    }

    public void displayFreeSlots() {
        for (ParkingFloor floor : parkingFloors) {
            floor.printFreeSlots();
        }
    }

}

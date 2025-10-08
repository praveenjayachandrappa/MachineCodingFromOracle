package parkinglot;

import java.util.ArrayList;
import java.util.List;

public class ParkingFloor {

    private int floorId;
    private List<ParkingSlot> slots;

    public ParkingFloor(int floorId,int carSlots,int bikeSlots,int truckSlots){
        this.floorId=floorId;

        slots=new ArrayList<>();
        int slotId=1;

        for (int i = 0; i <carSlots ; i++) {
            slots.add(new ParkingSlot(slotId++,VehicleType.CAR));
        }

        for (int i = 0; i <bikeSlots ; i++) {

            slots.add(new ParkingSlot(slotId++,VehicleType.BIKE));
        }

        for (int i = 0; i <truckSlots ; i++) {

            slots.add(new ParkingSlot(slotId++,VehicleType.TRUCK));
        }
    }

    //asking parkingFloor to check free parking slot
    public ParkingSlot getFreeSlot(Vehicle vehicle){

        for (ParkingSlot slot : slots) {
            if(slot.canPark(vehicle)){
                return slot;
            }
        }
        return null;
    }

    public void printFreeSlots(){
        for (ParkingSlot slot : slots) {
            if(slot.isFree()){
                System.out.print(slot.getSlotId()+",");
            }
        }

        System.out.println();
    }
}

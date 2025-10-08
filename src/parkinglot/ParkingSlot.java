package parkinglot;

public class ParkingSlot {
    private int slotId;
    private VehicleType vehicleType;
    private boolean isFree;
    private Vehicle parkedVehicle;

    public ParkingSlot(int slotId, VehicleType vehicleType) {
        this.slotId = slotId;
        this.vehicleType = vehicleType;
        this.isFree=true;
    }

    //canpark,park,unpark Isfree, getSlotId

    public boolean canPark(Vehicle vehicle){
        return this.isFree && this.vehicleType==vehicle.getVehicleType();
    }

    public void park(Vehicle vehicle){
        this.isFree=false;
        this.parkedVehicle=vehicle;
    }

    public void unPark(Vehicle vehicle){
        this.parkedVehicle=null;
        this.isFree=true;
    }

    public boolean isFree(){
      return isFree;
    }

    public int getSlotId(){
        return slotId;
    }
}

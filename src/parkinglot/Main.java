package parkinglot;

public class Main {
    public static void main(String[] args) {
        ParkingLot lot = new ParkingLot(2, 20, 20, 20);

        Vehicle car1 = new Vehicle("KA-01-1234", VehicleType.CAR);
        Vehicle bike1 = new Vehicle("KA-02-5678", VehicleType.BIKE);

        Vehicle truck = new Vehicle("KA-02-5678", VehicleType.TRUCK);

        Ticket t1 = lot.parkVehicle(car1);
        Ticket t2 = lot.parkVehicle(bike1);
        Ticket t3 = lot.parkVehicle(truck);



       // lot.displayFreeSlots();

        try { Thread.sleep(2000); } catch (Exception e) {}

        lot.unParkVehicle(t1);
        lot.unParkVehicle(t3);
        lot.displayFreeSlots();
    }
}
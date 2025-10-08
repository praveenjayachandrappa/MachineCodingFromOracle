package parkinglot;

public class Vehicle {
    private String regNumber;
    private VehicleType vehicleType;

    public Vehicle(String regNumber, VehicleType vehicleType) {
        this.regNumber = regNumber;
        this.vehicleType = vehicleType;
    }

    public String getRegNumber() {
        return regNumber;
    }

    public VehicleType getVehicleType() {
        return vehicleType;
    }
}

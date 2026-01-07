public class Vehicle {

    private final String vehicleId;
    private final String ownerName;
    private String vehicleType;

    public Vehicle(String vehicleId, String ownerName, String vehicleType) {
        this.vehicleId = vehicleId;
        this.ownerName = ownerName;
        this.vehicleType = vehicleType;
    }

    public Vehicle(String ownerName, String vehicleId) {
        this.ownerName = ownerName;
        this.vehicleId = vehicleId;
    }

    public String getVehicleId() {
        return vehicleId;
    }

    public String getOwnerName() {
        return ownerName;
    }

    public String getVehicleType() {
        return vehicleType;
    }
}

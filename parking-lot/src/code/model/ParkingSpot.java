package code.model;

import code.model.constants.ParkingSpotStatus;
import code.model.constants.ParkingSpotType;
import code.model.constants.VehicleType;

public class ParkingSpot extends BaseModel {
    private String number;
    private VehicleType vehicleType;
    private ParkingSpotType parkingSpotType;
    private ParkingSpotStatus parkingSpotStatus;
    private Vehicle vehicle;
    public ParkingSpot(){}

    public ParkingSpot(String number, VehicleType vehicleType, ParkingSpotType parkingSpotType, ParkingSpotStatus parkingSpotStatus, Vehicle vehicle) {
        this.number = number;
        this.vehicleType = vehicleType;
        this.parkingSpotType = parkingSpotType;
        this.parkingSpotStatus = parkingSpotStatus;
        this.vehicle = vehicle;
    }

    public String getNumber() {
        return number;
    }

    public void setNumber(String number) {
        this.number = number;
    }

    public VehicleType getVehicleType() {
        return vehicleType;
    }

    public void setVehicleType(VehicleType vehicleType) {
        this.vehicleType = vehicleType;
    }

    public ParkingSpotType getParkingSpotType() {
        return parkingSpotType;
    }

    public void setParkingSpotType(ParkingSpotType parkingSpotType) {
        this.parkingSpotType = parkingSpotType;
    }

    public ParkingSpotStatus getParkingSpotStatus() {
        return parkingSpotStatus;
    }

    public void setParkingSpotStatus(ParkingSpotStatus parkingSpotStatus) {
        this.parkingSpotStatus = parkingSpotStatus;
    }

    public Vehicle getVehicle() {
        return vehicle;
    }

    public void setVehicle(Vehicle vehicle) {
        this.vehicle = vehicle;
    }
}

package code.model;

import code.model.constants.ParkingFloorStatus;

import java.util.List;

public class ParkingFloor {
    private int id;
    private int floorNumber;
    private List<ParkingSpot> parkingSpotList;
    private List<Gate> gates;
    private ParkingFloorStatus parkingFloorStatus;

    public ParkingFloor(int id, int floorNumber, List<ParkingSpot> parkingSpotList, List<Gate> gates, ParkingFloorStatus parkingFloorStatus) {
        this.id = id;
        this.floorNumber = floorNumber;
        this.parkingSpotList = parkingSpotList;
        this.gates = gates;
        this.parkingFloorStatus = parkingFloorStatus;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getFloorNumber() {
        return floorNumber;
    }

    public void setFloorNumber(int floorNumber) {
        this.floorNumber = floorNumber;
    }

    public List<ParkingSpot> getParkingSpotList() {
        return parkingSpotList;
    }

    public void setParkingSpotList(List<ParkingSpot> parkingSpotList) {
        this.parkingSpotList = parkingSpotList;
    }

    public List<Gate> getGates() {
        return gates;
    }

    public void setGates(List<Gate> gates) {
        this.gates = gates;
    }

    public ParkingFloorStatus getParkingFloorStatus() {
        return parkingFloorStatus;
    }

    public void setParkingFloorStatus(ParkingFloorStatus parkingFloorStatus) {
        this.parkingFloorStatus = parkingFloorStatus;
    }
}

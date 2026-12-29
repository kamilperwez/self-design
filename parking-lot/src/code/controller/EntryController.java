package code.controller;

import code.model.Ticket;
import code.model.Vehicle;
import code.model.constants.VehicleType;
import code.service.ParkingLotService;

public class EntryController {
    private final ParkingLotService parkingLotService;

    public EntryController(ParkingLotService parkingLotService) {
        this.parkingLotService = parkingLotService;
    }

    public Ticket processEntry(int parkingLotId, String vehicleNumber, int gateId,
                               VehicleType vehicleType) {
        if (vehicleNumber == null || vehicleNumber.trim().isEmpty()) {
            throw new IllegalArgumentException("Vehicle number is required");
        }
        Vehicle vehicle = new Vehicle(vehicleNumber.trim().toUpperCase(), vehicleType);
        return parkingLotService.generateTicket(parkingLotId, vehicle, gateId);
    }
}

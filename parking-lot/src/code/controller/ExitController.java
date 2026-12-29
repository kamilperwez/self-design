package code.controller;

import code.model.Bill;
import code.service.ParkingLotService;

public class ExitController {
    private final ParkingLotService parkingLotService;

    public ExitController(ParkingLotService parkingLotService) {
        this.parkingLotService = parkingLotService;
    }

    public Bill processExit(int parkingLotId, int ticketId, int gateId) {
        return parkingLotService.generateBill(parkingLotId, ticketId, gateId);
    }
}

package code.controller;

import code.model.ParkingLot;
import code.model.ParkingSpot;
import code.model.Ticket;
import code.model.Bill;
import code.service.ParkingLotService;

import java.util.List;

public class StatusController {
    private final ParkingLotService parkingLotService;

    public StatusController(ParkingLotService parkingLotService) {
        this.parkingLotService = parkingLotService;
    }

    public ParkingLot getStatus(int parkingLotId) {
        return parkingLotService.getParkingLot(parkingLotId);
    }

    public List<ParkingSpot> getParkingSpots() {
        return parkingLotService.getParkingSpots();
    }

    public List<Ticket> getActiveTickets() {
        return parkingLotService.getActiveTickets();
    }

    public List<Bill> getBills() {
        return parkingLotService.getBills();
    }
}

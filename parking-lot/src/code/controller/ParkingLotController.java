package code.controller;

import code.service.ParkingLotService;

public class ParkingLotController {
    private final EntryController entryController;
    private final ExitController exitController;
    private final StatusController statusController;

    public ParkingLotController(ParkingLotService parkingLotService) {
        this.entryController = new EntryController(parkingLotService);
        this.exitController = new ExitController(parkingLotService);
        this.statusController = new StatusController(parkingLotService);
    }

    public EntryController entry() {
        return entryController;
    }

    public ExitController exit() {
        return exitController;
    }

    public StatusController status() {
        return statusController;
    }
}

package code.controller;

import code.service.InitializationService;
import code.service.ParkingLotService;

public class ParkingLotController {
    private ParkingLotService parkingLotService;
    private InitializationService initializationService;

    public ParkingLotController(){
        this.parkingLotService=new ParkingLotService();

    }

}

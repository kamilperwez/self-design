package code.service;

import code.model.ParkingLot;
import code.repository.*;

public class InitializationService {
    private GateRepository gateRepository;
    private ParkingLotRepository parkingLotRepository;
    private ParkingSpotRepository parkingSpotRepository;
    private ParkingFloorRepository parkingFloorRepository;
    private OperatorRepository operatorRepository;

    public InitializationService(GateRepository gateRepository, ParkingLotRepository parkingLotRepository, ParkingSpotRepository parkingSpotRepository, ParkingFloorRepository parkingFloorRepository, OperatorRepository operatorRepository) {
        this.gateRepository = gateRepository;
        this.parkingLotRepository = parkingLotRepository;
        this.parkingSpotRepository = parkingSpotRepository;
        this.parkingFloorRepository = parkingFloorRepository;
        this.operatorRepository = operatorRepository;
    }

    public void init(){
        System.out.println("*******  STARTING INITIALIZATION  *******");
        ParkingLot parkingLot=new ParkingLot();
        System.out.println(" EVENT PARKING LOT ");
        parkingLot.setName("KAMIL KA PARKING LOT ");
        parkingLot.setAddress(" BENGALURU ");
    }
}

package code.service;

import code.model.*;
import code.model.constants.*;
import code.repository.*;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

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
        parkingLot.setParkingLotStatus(ParkingLotStatus.AVAILABLE);
        parkingLot.setCapacity(100);
        parkingLot.setVehicleTypesSupported(List.of(VehicleType.FOUR_WHEELER,VehicleType.TWO_WHEELER));
        parkingLot=parkingLotRepository.save(parkingLot);

        //adding Floors
        for (int i=1;i<=10;i++){
            ParkingFloor parkingFloor=new ParkingFloor();
            parkingFloor.setFloorNumber(i);
            parkingFloor.setParkingFloorStatus(ParkingFloorStatus.AVAILABLE);
            List<ParkingSpot> parkingSpotList=new ArrayList<>();
            for(int j=1;j<=10;j++){
                ParkingSpot parkingSpot=new ParkingSpot();
                parkingSpot.setNumber(i+":"+j);
                parkingSpot.setParkingSpotStatus(ParkingSpotStatus.AVAILABLE);
                parkingSpot.setVehicleType((j%2==0?VehicleType.FOUR_WHEELER:VehicleType.TWO_WHEELER));
                parkingSpot=parkingSpotRepository.save(parkingSpot);
                parkingSpotList.add(parkingSpot);

            }

            //Operator-hard coded later add crate different service/controller
            Operator operator=new Operator();
            operator.setName("Human Being");
            operator.setPhone("999999");
            operator.setCreateAt(LocalDateTime.now());
            operator=operatorRepository.save(operator);

            //Gate
            Gate entryGate=new Gate();
            entryGate.setGateStatus(GateStatus.OPEN);
            entryGate.setGateType(GateType.ENTRY);
            entryGate.setOperator(operator);
            entryGate=gateRepository.save(entryGate);

            Gate exitGate=new Gate();
            exitGate.setGateStatus(GateStatus.OPEN);
            exitGate.setGateType(GateType.ENTRY);
            exitGate.setOperator(operator);
            exitGate=gateRepository.save(exitGate);

            List<Gate> gates=new ArrayList<>();
            gates.add(entryGate);
            gates.add(exitGate);
            parkingFloor.setParkingSpotList(parkingSpotList);
            parkingFloor=parkingFloorRepository.save(parkingFloor);
        }


    }
}

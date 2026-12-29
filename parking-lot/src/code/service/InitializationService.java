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
    private TicketRepository ticketRepository;
    private BillRepository billRepository;
    private VehicleRepository vehicleRepository;

    public InitializationService() {
        this.gateRepository = new GateRepository();
        this.parkingLotRepository = new ParkingLotRepository();
        this.parkingSpotRepository = new ParkingSpotRepository();
        this.parkingFloorRepository = new ParkingFloorRepository();
        this.operatorRepository = new OperatorRepository();
        this.ticketRepository = new TicketRepository();
        this.billRepository = new BillRepository();
        this.vehicleRepository = new VehicleRepository();
    }

    public void init(){
        if (!parkingLotRepository.getAllParkingLot().isEmpty()) {
            return;
        }

        System.out.println("*******  STARTING INITIALIZATION  *******");
        ParkingLot parkingLot = new ParkingLot();
        parkingLot.setName("KAMIL KA PARKING LOT");
        parkingLot.setAddress("BENGALURU");
        parkingLot.setParkingLotStatus(ParkingLotStatus.AVAILABLE);
        parkingLot.setCapacity(100);
        parkingLot.setCurrentOccupancy(0);
        parkingLot.setVehicleTypesSupported(List.of(VehicleType.FOUR_WHEELER, VehicleType.TWO_WHEELER));

        List<ParkingFloor> floors = new ArrayList<>();
        for (int i = 1; i <= 10; i++) {
            ParkingFloor parkingFloor = new ParkingFloor();
            parkingFloor.setFloorNumber(i);
            parkingFloor.setParkingFloorStatus(ParkingFloorStatus.AVAILABLE);

            List<ParkingSpot> parkingSpotList = new ArrayList<>();
            for (int j = 1; j <= 10; j++) {
                ParkingSpot parkingSpot = new ParkingSpot();
                parkingSpot.setNumber(i + ":" + j);
                parkingSpot.setParkingSpotStatus(ParkingSpotStatus.AVAILABLE);
                parkingSpot.setVehicleType(j % 2 == 0
                        ? VehicleType.FOUR_WHEELER
                        : VehicleType.TWO_WHEELER);
                parkingSpotList.add(parkingSpotRepository.save(parkingSpot));
            }

            Operator operator = new Operator();
            operator.setName("Operator " + i);
            operator.setPhone("9999999999");
            operator.setCreateAt(LocalDateTime.now());
            operator = operatorRepository.save(operator);

            Gate entryGate = new Gate();
            entryGate.setGateStatus(GateStatus.OPEN);
            entryGate.setGateType(GateType.ENTRY);
            entryGate.setOperator(operator);
            entryGate = gateRepository.save(entryGate);

            Gate exitGate = new Gate();
            exitGate.setGateStatus(GateStatus.OPEN);
            exitGate.setGateType(GateType.EXIT);
            exitGate.setOperator(operator);
            exitGate = gateRepository.save(exitGate);

            parkingFloor.setParkingSpotList(parkingSpotList);
            parkingFloor.setGates(List.of(entryGate, exitGate));
            floors.add(parkingFloorRepository.save(parkingFloor));
        }

        parkingLot.setFloors(floors);
        parkingLotRepository.save(parkingLot);
        System.out.println("*******  INITIALIZATION COMPLETE  *******");
    }

    public ParkingLotService getParkingLotService() {
        return new ParkingLotService(
                parkingLotRepository,
                parkingSpotRepository,
                gateRepository,
                ticketRepository,
                billRepository,
                vehicleRepository);
    }
}

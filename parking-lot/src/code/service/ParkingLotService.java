package code.service;

import code.model.*;
import code.model.constants.ParkingSpotStatus;
import code.repository.GateRepository;
import code.repository.ParkingLotRepository;
import code.repository.ParkingSpotRepository;
import code.repository.TicketRepository;
import code.service.slotAllocationStrategy.SlotAllocationStrategies;
import code.service.slotAllocationStrategy.SlotAllocationStrategy;
import code.service.slotAllocationStrategy.SlotAllocationStrategyFactory;

import java.time.LocalDateTime;

public class ParkingLotService {

    private GateRepository gateRepository;
    private ParkingLotRepository parkingLotRepository;
    private ParkingSpotRepository parkingSpotRepository;
    private TicketRepository ticketRepository;

    public ParkingLotService() {
        this.parkingSpotRepository=new ParkingSpotRepository();
        this.ticketRepository=new TicketRepository();
        this.parkingLotRepository=new ParkingLotRepository();
        this.gateRepository=new GateRepository();
    }

    public Ticket generateTicket(int parkingLotId, Vehicle vehicle, int gateId){
        ParkingLot parkingLot=parkingLotRepository.getById(parkingLotId);
        SlotAllocationStrategy slotAllocationStrategy= SlotAllocationStrategyFactory.getSlotAllocationStrategy(SlotAllocationStrategies.LINEAR);
        ParkingSpot parkingSpot=slotAllocationStrategy.getSlotForVehicle(parkingLot,vehicle);

        Gate gate=gateRepository.getById(gateId);
        Ticket ticket=new Ticket();
        ticket.setVehicle(vehicle);
        ticket.setParkingSpot(parkingSpot);
        ticket.setEntryGate(gate);
        ticket.setEntryTime(LocalDateTime.now());

        parkingSpot.setParkingSpotStatus(ParkingSpotStatus.OCCUPIED);
        parkingSpot.setVehicle(vehicle);
        parkingSpotRepository.save(parkingSpot);
        ticketRepository.save(ticket);
        return ticket;
    }
    public Bill generateBill(int parkingLotId, int ticketId, int gateId ){
        Bill bill=new Bill();
        ParkingLot parkingLot=parkingLotRepository.getById(parkingLotId);
        Ticket ticket=ticketRepository.getById(ticketId);
        Gate gate=gateRepository.getById(gateId);
        return bill;

    }
}

package code.service;

import code.model.*;
import code.model.constants.BillStatus;
import code.model.constants.ParkingSpotStatus;
import code.model.constants.PaymentMode;
import code.repository.*;
import code.service.billingStrategy.BillCalculationStrategies;
import code.service.billingStrategy.BillCalculationStrategy;
import code.service.billingStrategy.BillCalculationStrategyFactory;
import code.service.slotAllocationStrategy.SlotAllocationStrategies;
import code.service.slotAllocationStrategy.SlotAllocationStrategy;
import code.service.slotAllocationStrategy.SlotAllocationStrategyFactory;

import java.time.LocalDateTime;

public class ParkingLotService {

    private GateRepository gateRepository;
    private ParkingLotRepository parkingLotRepository;
    private ParkingSpotRepository parkingSpotRepository;
    private TicketRepository ticketRepository;
    private BillRepository billRepository;
    private VehicleRepository vehicleRepository;

    public ParkingLotService(ParkingLotRepository parkingLotRepository,
                             ParkingSpotRepository parkingSpotRepository,
                             GateRepository gateRepository,
                             TicketRepository ticketRepository,
                             BillRepository billRepository,
                             VehicleRepository vehicleRepository) {
        this.parkingLotRepository = parkingLotRepository;
        this.parkingSpotRepository = parkingSpotRepository;
        this.gateRepository = gateRepository;
        this.ticketRepository = ticketRepository;
        this.billRepository = billRepository;
        this.vehicleRepository = vehicleRepository;
    }

    public Ticket generateTicket(int parkingLotId, Vehicle vehicle, int gateId){
        ParkingLot parkingLot=parkingLotRepository.getById(parkingLotId);
        vehicleRepository.save(vehicle);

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
        parkingLot.setCurrentOccupancy(parkingLot.getCurrentOccupancy() + 1);
        parkingLotRepository.save(parkingLot);
        return ticketRepository.save(ticket);
    }

    public Bill generateBill(int parkingLotId, int ticketId, int gateId){
        ParkingLot parkingLot=parkingLotRepository.getById(parkingLotId);
        Ticket ticket=ticketRepository.getById(ticketId);
        gateRepository.getById(gateId);
        double occupancyRatio=parkingLot.getCurrentOccupancy()*1.0/parkingLot.getCapacity();
        BillCalculationStrategy billCalculationStrategy = BillCalculationStrategyFactory.getBillCalculationStrategy(BillCalculationStrategies.SIMPLE);
        double totalCost=billCalculationStrategy.calculateBill(ticket,occupancyRatio);

        Bill newBill=new Bill();
        newBill.setExitTime(LocalDateTime.now());
        newBill.setAmount(totalCost);
        newBill.setTicket(ticket);
        newBill.setPaymentMode(PaymentMode.CASH);
        newBill.setPaymentReferenceNumber("XYZ" + System.currentTimeMillis());
        newBill.setBillStatus(BillStatus.PAID);

        ParkingSpot parkingSpot=ticket.getParkingSpot();
        parkingSpot.setParkingSpotStatus(ParkingSpotStatus.AVAILABLE);
        parkingSpot.setVehicle(null);
        parkingSpotRepository.save(parkingSpot);

        parkingLot.setCurrentOccupancy(Math.max(0, parkingLot.getCurrentOccupancy()-1));
        parkingLotRepository.save(parkingLot);
        ticketRepository.delete(ticketId);

        return billRepository.save(newBill);
    }

    public ParkingLot getParkingLot(int parkingLotId){
        return parkingLotRepository.getById(parkingLotId);
    }

    public java.util.List<ParkingSpot> getParkingSpots(){
        return parkingSpotRepository.getAllParkingSpots();
    }

    public java.util.List<Ticket> getActiveTickets(){
        return ticketRepository.getAllTickets();
    }

    public java.util.List<Bill> getBills(){
        return billRepository.getAllBills();
    }
}

import code.controller.ParkingLotController;
import code.model.Bill;
import code.model.ParkingLot;
import code.model.ParkingSpot;
import code.model.Ticket;
import code.model.constants.ParkingSpotStatus;
import code.model.constants.VehicleType;
import code.service.InitializationService;
import code.service.ParkingLotService;

import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        InitializationService initializationService = new InitializationService();
        initializationService.init();

        ParkingLotService parkingLotService = initializationService.getParkingLotService();
        ParkingLotController controller = new ParkingLotController(parkingLotService);

        Scanner scanner = new Scanner(System.in);
        int parkingLotId = 1;
        int entryGateId = 1;
        int exitGateId = 2;

        while (true) {
            System.out.println("\n========== PARKING LOT CUI ==========");
            System.out.println("1. Vehicle entry");
            System.out.println("2. Vehicle exit");
            System.out.println("3. View parking status");
            System.out.println("4. View active tickets");
            System.out.println("5. View paid bills");
            System.out.println("6. Exit application");
            System.out.print("Choose option: ");

            String choice = scanner.nextLine().trim();
            try {
                switch (choice) {
                    case "1": {
                        System.out.print("Vehicle number: ");
                        String vehicleNumber = scanner.nextLine();
                        System.out.print("Vehicle type (1=Two Wheeler, 2=Four Wheeler): ");
                        String vehicleTypeChoice = scanner.nextLine().trim();
                        VehicleType vehicleType = "2".equals(vehicleTypeChoice)
                                ? VehicleType.FOUR_WHEELER
                                : VehicleType.TWO_WHEELER;

                        Ticket ticket = controller.entry().processEntry(
                                parkingLotId, vehicleNumber, entryGateId, vehicleType);
                        System.out.println("Ticket generated successfully!");
                        System.out.println("Ticket ID: " + ticket.getId());
                        System.out.println("Spot: " + ticket.getParkingSpot().getNumber());
                        System.out.println("Entry time: " + ticket.getEntryTime());
                        break;
                    }
                    case "2": {
                        System.out.print("Ticket ID: ");
                        int ticketId = Integer.parseInt(scanner.nextLine().trim());
                        Bill bill = controller.exit().processExit(parkingLotId, ticketId, exitGateId);
                        System.out.println("Payment successful!");
                        System.out.println("Bill ID: " + bill.getId());
                        System.out.println("Amount: INR " + String.format("%.2f", bill.getAmount()));
                        System.out.println("Payment reference: " + bill.getPaymentReferenceNumber());
                        break;
                    }
                    case "3": {
                        ParkingLot parkingLot = controller.status().getStatus(parkingLotId);
                        List<ParkingSpot> spots = controller.status().getParkingSpots();
                        long available = spots.stream()
                                .filter(spot -> spot.getParkingSpotStatus() == ParkingSpotStatus.AVAILABLE)
                                .count();
                        long occupied = spots.size() - available;
                        System.out.println("Parking lot: " + parkingLot.getName());
                        System.out.println("Address: " + parkingLot.getAddress());
                        System.out.println("Capacity: " + parkingLot.getCapacity());
                        System.out.println("Available spots: " + available);
                        System.out.println("Occupied spots: " + occupied);
                        break;
                    }
                    case "4": {
                        List<Ticket> tickets = controller.status().getActiveTickets();
                        if (tickets.isEmpty()) {
                            System.out.println("No active tickets.");
                        } else {
                            for (Ticket ticket : tickets) {
                                System.out.println("Ticket " + ticket.getId()
                                        + " | Vehicle " + ticket.getVehicle().getVehicleNumber()
                                        + " | Spot " + ticket.getParkingSpot().getNumber()
                                        + " | Entry " + ticket.getEntryTime());
                            }
                        }
                        break;
                    }
                    case "5": {
                        List<Bill> bills = controller.status().getBills();
                        if (bills.isEmpty()) {
                            System.out.println("No paid bills.");
                        } else {
                            for (Bill bill : bills) {
                                System.out.println("Bill " + bill.getId()
                                        + " | Ticket " + bill.getTicket().getId()
                                        + " | Amount INR " + String.format("%.2f", bill.getAmount())
                                        + " | Exit " + bill.getExitTime());
                            }
                        }
                        break;
                    }
                    case "6": {
                        System.out.println("Goodbye!");
                        return;
                    }
                    default:
                        System.out.println("Invalid option. Please choose 1 to 6.");
                }
            } catch (Exception exception) {
                System.out.println("Error: " + exception.getMessage());
            }
        }
    }
}
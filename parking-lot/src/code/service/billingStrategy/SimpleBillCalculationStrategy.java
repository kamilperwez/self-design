package code.service.billingStrategy;

import code.model.Bill;
import code.model.Ticket;

import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;

public class SimpleBillCalculationStrategy implements BillCalculationStrategy{

    @Override
    public Bill generateBill(Ticket ticket) {
        LocalDateTime entryTime= ticket.getEntryTime();
        LocalDateTime exitTime=LocalDateTime.now();
        long numberOfSeconds= ChronoUnit.SECONDS.between(entryTime,exitTime);
        int numberOfHours=(int)(Math.ceil(numberOfSeconds/3600.0));
        int initialCost=CostConfiguration.initialHourCostMap.get(ticket.getVehicle().getVehicleType());
        int additionalCost=CostConfiguration.additionalHourCostMap.get(ticket.getVehicle().getVehicleType())*(numberOfHours-1);
        Bill newBill=newBill();
        return newBill;
    }
}

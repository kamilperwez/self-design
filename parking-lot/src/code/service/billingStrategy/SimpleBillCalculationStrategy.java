package code.service.billingStrategy;

import code.model.Bill;
import code.model.Ticket;
import code.model.constants.BillStatus;
import code.model.constants.PaymentMode;

import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;

public class SimpleBillCalculationStrategy implements BillCalculationStrategy{

    private static SimpleBillCalculationStrategy instance;

    public static SimpleBillCalculationStrategy getInstance(){
        if(instance==null){
            synchronized (SimpleBillCalculationStrategy.class){
                if(instance==null){
                    instance=new SimpleBillCalculationStrategy();
                }
            }
        }
        return instance;
    }

    @Override
    public double calculateBill(Ticket ticket, double occupancyRatio) {
        LocalDateTime entryTime= ticket.getEntryTime();
        LocalDateTime exitTime=LocalDateTime.now();
        long numberOfSeconds= ChronoUnit.SECONDS.between(entryTime,exitTime);
        int numberOfHours=(int)(Math.ceil(numberOfSeconds/3600.0));
        if (numberOfHours < 1) {
            numberOfHours = 1;
        }
        int initialCost=CostConfiguration.initialHourCostMap.get(ticket.getVehicle().getVehicleType());
        int additionalCost=CostConfiguration.additionalHourCostMap.get(ticket.getVehicle().getVehicleType())*(numberOfHours-1);
        double totalCost=initialCost+additionalCost;

        return totalCost;
    }
}

package code.service.billingStrategy;

import code.model.Bill;
import code.model.Ticket;
import code.model.constants.BillStatus;
import code.model.constants.PaymentMode;

import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;

public class SurgeBillCalculationStrategy implements BillCalculationStrategy{

    private static SurgeBillCalculationStrategy instance;

    public static SurgeBillCalculationStrategy getInstance(){
        if(instance==null){
            synchronized (SurgeBillCalculationStrategy.class){
                if(instance==null){
                    instance=new SurgeBillCalculationStrategy();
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
        int initialCost=CostConfiguration.initialHourCostMap.get(ticket.getVehicle().getVehicleType());
        int additionalCost=CostConfiguration.additionalHourCostMap.get(ticket.getVehicle().getVehicleType())*(numberOfHours-1);
        double totalCost=initialCost+additionalCost;

        //surge calculation
        if(occupancyRatio >=0.5 && occupancyRatio<0.75){
            totalCost=totalCost*CostConfiguration.surgeFactor*1.5;
        }
        else if(occupancyRatio>=0.75 && occupancyRatio<0.9){
            totalCost=totalCost*CostConfiguration.surgeFactor*1.8;
        }
        else if(occupancyRatio>=0.9){
            totalCost=totalCost*CostConfiguration.surgeFactor*2.0;
        }


        Bill newBill=new Bill();
        newBill.setExitTime(exitTime);
        newBill.setAmount(totalCost);
        newBill.setCreateAt(entryTime);
        newBill.setPaymentMode(PaymentMode.CASH);
        newBill.setPaymentReferenceNumber("XYZ123456");
        newBill.setBillStatus(BillStatus.PAID);
        return totalCost;
    }
}

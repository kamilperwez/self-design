package code.service.billingStrategy;

import code.model.Bill;
import code.model.Ticket;

public interface BillCalculationStrategy {

    public double calculateBill(Ticket ticket, double occupancyRatio);
}

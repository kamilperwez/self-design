package code.service.billingStrategy;

import code.model.Bill;
import code.model.Ticket;

public interface BillCalculationStrategy {

    public Bill generateBill(Ticket ticket, double occupancyRatio);
}

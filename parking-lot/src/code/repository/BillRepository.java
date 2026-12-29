package code.repository;

import code.exception.BillNotFoundException;
import code.model.Bill;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class BillRepository {

    private HashMap<Integer, Bill> bills;
    private static int idCounter = 1;

    public BillRepository() {
        this.bills = new HashMap<>();
    }

    public BillRepository(HashMap<Integer, Bill> bills) {
        this.bills = bills;
    }

    public Bill getById(int id) {
        if (bills.containsKey(id)) {
            return bills.get(id);
        } else {
            throw new BillNotFoundException("Bill with id: " + id + " not found");
        }
    }

    public Bill save(Bill bill) {
        if (bill.getId() == 0) {
            bill.setId(idCounter++);
        }

        bills.put(bill.getId(), bill);
        return bill;
    }

    public void delete(int billId) {
        bills.remove(billId);
    }

    public List<Bill> getAllBills() {
        return new ArrayList<>(bills.values());
    }
}

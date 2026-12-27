package code.service.slotAllocationStrategy;

import code.model.ParkingLot;
import code.model.ParkingSpot;
import code.model.Vehicle;

public interface SlotAllocationStrategy {
    public ParkingSpot getSlotForVehicle(ParkingLot parkingLot, Vehicle vehicle);

}

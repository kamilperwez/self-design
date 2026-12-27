package code.service.slotAllocationStrategy;

import code.model.ParkingLot;
import code.model.ParkingSpot;
import code.model.Vehicle;

public class NearEntryExitSlotAllocationStrategy implements SlotAllocationStrategy{
    @Override
    public ParkingSpot getSlotForVehicle(ParkingLot parkingLot, Vehicle vehicle) {
        return null;
    }
}

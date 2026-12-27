package code.service.slotAllocationStrategy;

import code.exception.ParkingSpotNotFoundException;
import code.model.ParkingFloor;
import code.model.ParkingLot;
import code.model.ParkingSpot;
import code.model.Vehicle;
import code.model.constants.ParkingSpotStatus;

import java.util.List;

public class LinearSlotAllocationStrategy implements SlotAllocationStrategy{
    @Override
    public ParkingSpot getSlotForVehicle(ParkingLot parkingLot, Vehicle vehicle) {
        List<ParkingFloor> parkingFloorList=parkingLot.getFloors();
        for(ParkingFloor parkingFloor: parkingFloorList){
            for(ParkingSpot parkingSpot :parkingFloor.getParkingSpotList()){
                if(parkingSpot.getVehicleType().equals(vehicle.getVehicleType())  &&
                        parkingSpot.getParkingSpotStatus().equals(ParkingSpotStatus.AVAILABLE)){
                    return parkingSpot;
                }
            }
        }
        throw new ParkingSpotNotFoundException("Parking Spot Not Found for Vehicle "+vehicle.getVehicleNumber()+" : "+vehicle.getVehicleType());

    }
}

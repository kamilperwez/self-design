package code.repository;

import code.exception.ParkingLotNotFoundException;
import code.model.ParkingLot;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class ParkingLotRepository {
    private HashMap<Integer, ParkingLot> parkingLots;

    private static int idCounter = 1;

    public ParkingLotRepository() {
        this.parkingLots = new HashMap<>();
    }

    public ParkingLotRepository(HashMap<Integer, ParkingLot> ParkingLot) {
        this.parkingLots = ParkingLot;
    }

    public ParkingLot getById(int id) {
        if (parkingLots.containsKey(id)) {
            return parkingLots.get(id);
        } else {
            throw new ParkingLotNotFoundException(" ParkingLot with id : " + id + " not found");
        }
    }

    public ParkingLot save(ParkingLot parkingFloor) {
        if (!parkingLots.containsKey(parkingFloor.getId())) {
            parkingFloor.setId(idCounter++);
        }
        parkingLots.put(parkingFloor.getId(), parkingFloor);
        return parkingFloor;
    }

    public void delete(int ParkingLotId) {
        parkingLots.remove(ParkingLotId);
    }

    public List<ParkingLot> getAllParkingLot() {
        return new ArrayList<>(parkingLots.values());
    }
}

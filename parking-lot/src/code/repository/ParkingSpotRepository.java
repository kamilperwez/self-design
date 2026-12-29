package code.repository;

import code.exception.ParkingSpotNotFoundException;
import code.model.ParkingSpot;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class ParkingSpotRepository {
    private HashMap<Integer, ParkingSpot> parkingSpots;
    private static int idCounter=1;
    public ParkingSpotRepository(){
        this.parkingSpots = new HashMap<>();
    }

    public ParkingSpotRepository(HashMap<Integer, ParkingSpot> parkingSpots) {
        this.parkingSpots = parkingSpots;
    }
    public ParkingSpot getById(int id){
        if(parkingSpots.containsKey(id)){
            return parkingSpots.get(id);
        }
        else{
            throw new ParkingSpotNotFoundException(" ParkingSpot with id : "+id+" not found");
        }
    }
    public ParkingSpot save(ParkingSpot parkingSpot){
        if(!parkingSpots.containsKey(parkingSpot.getId())){
            parkingSpot.setId(idCounter++);
        }
        parkingSpots.put(parkingSpot.getId(),parkingSpot);
        return parkingSpot;
    }

    public void delete(int parkingSpotId){
        parkingSpots.remove(parkingSpotId);
    }
    public List<ParkingSpot> getAllParkingSpots(){
        return new ArrayList<>(parkingSpots.values());
    }
}

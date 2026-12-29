package code.repository;

import code.exception.ParkingFloorNotFoundException;
import code.model.ParkingFloor;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class ParkingFloorRepository {
    private HashMap<Integer, ParkingFloor> parkingFloors;

    private static int idCounter=1;
    public  ParkingFloorRepository(){
        this.parkingFloors = new HashMap<>();
    }

    public ParkingFloorRepository(HashMap<Integer, ParkingFloor> ParkingFloor) {
        this.parkingFloors = ParkingFloor;
    }
    public ParkingFloor getById(int id){
        if(parkingFloors.containsKey(id)){
            return parkingFloors.get(id);
        }
        else{
            throw new ParkingFloorNotFoundException(" ParkingFloorwith id : "+id+" not found");
        }
    }
    public ParkingFloor save(ParkingFloor parkingFloor){
        if(!parkingFloors.containsKey(parkingFloor.getId())){
            parkingFloor.setId(idCounter++);
        }
        parkingFloors.put(parkingFloor.getId(), parkingFloor);
        return parkingFloor;
    }

    public void delete(int ParkingFloord){
        parkingFloors.remove(ParkingFloord);
    }
    public List<ParkingFloor> getAllParkingFloor(){
        return new ArrayList<>(parkingFloors.values());
    }
}

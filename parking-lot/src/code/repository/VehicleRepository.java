
package code.repository;

import code.exception.VehicleNotFoundException;
import code.model.Vehicle;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class VehicleRepository {

    private HashMap<Integer, Vehicle> vehicles;
    private static int idCounter = 1;

    public VehicleRepository(HashMap<Integer, Vehicle> vehicles) {
        this.vehicles = vehicles;
    }

    public Vehicle getById(int id) {
        if (vehicles.containsKey(id)) {
            return vehicles.get(id);
        } else {
            throw new VehicleNotFoundException("Vehicle with id: " + id + " not found");
        }
    }

    // VehicleRepository
    public void save(Vehicle vehicle) {
        if (!vehicles.containsKey(vehicle.getId())) {
            vehicle.setId(idCounter++);
        }
        vehicles.put(vehicle.getId(), vehicle);
    }

    public void delete(int vehicleId) {
        vehicles.remove(vehicleId);
    }

    public List<Vehicle> getAllVehicles() {
        return new ArrayList<>(vehicles.values());
    }
}

package code.repository;

import code.exception.GateNotFoundException;
import code.model.Gate;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class GateRepository {
    private HashMap<Integer, Gate> gates;
    private static int idCounter=1;

    public GateRepository() {
        this.gates = new HashMap<>();
    }

    public GateRepository(HashMap<Integer, Gate> gates) {
        this.gates = gates;
    }
    public Gate getById(int id){
        if(gates.containsKey(id)){
            return gates.get(id);
        }
        else{
            throw new GateNotFoundException(" Gate with id : "+id+" not found");
        }
    }
    public Gate save(Gate gate){
        if(!gates.containsKey(gate.getId())){
            gate.setId(idCounter++);
        }
        gates.put(gate.getId(),gate);
        return gate;
    }

    public void delete(int gateId){
        gates.remove(gateId);
    }
    public List<Gate> getAllGates(){
        return new ArrayList<>(gates.values());
    }
}


package code.repository;

import code.exception.OperatorNotFoundException;
import code.model.Operator;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class OperatorRepository {

    private HashMap<Integer, Operator> operators;
    private static int idCounter = 1;

    public OperatorRepository(HashMap<Integer, Operator> operators) {
        this.operators = operators;
    }

    public Operator getById(int id) {
        if (operators.containsKey(id)) {
            return operators.get(id);
        } else {
            throw new OperatorNotFoundException("Operator with id: " + id + " not found");
        }
    }

    public Operator save(Operator operator) {
        if (operator.getId() == 0) {
            operator.setId(idCounter++);
        }

        operators.put(operator.getId(), operator);
        return operator;
    }

    public void delete(int operatorId) {
        operators.remove(operatorId);
    }

    public List<Operator> getAllOperators() {
        return new ArrayList<>(operators.values());
    }
}

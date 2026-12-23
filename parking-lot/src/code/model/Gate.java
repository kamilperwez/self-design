package code.model;

import code.model.constants.GateStatus;
import code.model.constants.GateType;

public class Gate {
    private int id;
    private GateType gateType;
    private GateStatus gateStatus;
    private Operator operator;

    public Gate(int id, GateType gateType, GateStatus gateStatus, Operator operator) {
        this.id = id;
        this.gateType = gateType;
        this.gateStatus = gateStatus;
        this.operator = operator;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public GateType getGateType() {
        return gateType;
    }

    public void setGateType(GateType gateType) {
        this.gateType = gateType;
    }

    public GateStatus getGateStatus() {
        return gateStatus;
    }

    public void setGateStatus(GateStatus gateStatus) {
        this.gateStatus = gateStatus;
    }

    public Operator getOperator() {
        return operator;
    }

    public void setOperator(Operator operator) {
        this.operator = operator;
    }
}

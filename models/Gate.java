package models;
import enums.GateType;

public abstract class Gate {
    protected final String id;

    public Gate(String id) {
        this.id = id;
    }

    public String getId() {
        return id;
    }
    public abstract GateType getType();
}

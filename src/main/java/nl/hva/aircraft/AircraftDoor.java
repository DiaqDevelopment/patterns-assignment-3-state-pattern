package nl.hva.aircraft;

import nl.hva.state.*;

public class AircraftDoor {
    State state;
    //TODO add fields as necessary


    private final String id;

    public AircraftDoor(String id) {
        this.id = id;
        //TODO initialise fields as necessary

    }

    //TODO implement methods correctly
    public String openDoor(){
        return null;
    }
    public String closeDoor() {
        return null;
    }
    public String armDoor() {
        return null;
    }
    public String lockDoor() {
        return null;
    }

    void setState(State state) {
        this.state = state;
    }

    public State getState() {
        return this.state;
    }
    public State getOpenState() {
        return null;
    }
    public State getClosedState() {
        return null;
    }
    public State getLockedState() {
        return null;
    }
    public State getArmedState() {
        return null;
    }
    public State getDeployedState() {
        return null;
    }

    public String toString() {
        StringBuilder status = new StringBuilder();
        status.append("\nnl.hva.aircraft.Aircraft Door: "+id);
        status.append("\n");
        status.append("nl.hva.state.State is " + state + "\n");
        return status.toString();
    }


}

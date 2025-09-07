package nl.hva.aircraft;

import nl.hva.state.*;

public class AircraftDoor {
    State openState;
    State closeState;
    State lockedState;
    State armedState;
    State slideDeployedState;
    State state;

    private final String id;

    public AircraftDoor(String id) {
        this.openState = new OpenState(this);
        this.closeState = new ClosedState(this);
        this.lockedState = new LockedState(this);
        this.armedState = new ArmedState(this);
        this.slideDeployedState = new SlideDeployedState(this);
        this.state = this.openState;

        this.id = id;
    }

    public String openDoor(){
        return this.state.openDoor();
    }
    public String closeDoor() {
        return this.state.closeDoor();
    }
    public String armDoor() {
        return this.state.armDoor();
    }
    public String lockDoor() {
        return this.state.lockDoor();
    }

    public void setState(State state) {
        this.state = state;
    }

    public State getState() {
        return this.state;
    }
    public State getOpenState() {
        return this.openState;
    }
    public State getClosedState() {
        return this.closeState;
    }
    public State getLockedState() {
        return this.lockedState;
    }
    public State getArmedState() {
        return this.armedState;
    }
    public State getDeployedState() {
        return this.slideDeployedState;
    }

    public String toString() {
        StringBuilder status = new StringBuilder();
        status.append("\nnl.hva.aircraft.Aircraft Door: "+id);
        status.append("\n");
        status.append("nl.hva.state.State is " + state + "\n");
        return status.toString();
    }


}

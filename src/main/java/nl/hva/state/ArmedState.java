package nl.hva.state;

import nl.hva.aircraft.AircraftDoor;

public class ArmedState implements State {
    private final AircraftDoor aircraftDoor;

    public ArmedState(AircraftDoor aircraftDoor) {
        this.aircraftDoor = aircraftDoor;
    }

    @Override
    public String lockDoor() {
        aircraftDoor.setState(aircraftDoor.getLockedState());
        return Messages.LOCKED_STATE_MESSAGE;
    }

    @Override
    public String closeDoor() {
        aircraftDoor.setState(aircraftDoor.getClosedState());
        return Messages.CLOSED_STATE_MESSAGE;
    }

    @Override
    public String openDoor() {
        aircraftDoor.setState(aircraftDoor.getDeployedState());
        return Messages.DOOR_NEEDS_RESETTING;
    }

    @Override
    public String armDoor() {
        return Messages.DOOR_CANNOT_PERFORM_THIS_ACTION;
    }

    @Override
    public String toString() {
        return Messages.ARMED_STATE_MESSAGE;
    }
}

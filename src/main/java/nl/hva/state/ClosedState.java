package nl.hva.state;

import nl.hva.aircraft.AircraftDoor;

public class ClosedState implements State {
    private final AircraftDoor aircraftDoor;

    public ClosedState(AircraftDoor aircraftDoor) {
        this.aircraftDoor = aircraftDoor;
    }

    @Override
    public String lockDoor() {
        return "";
    }

    @Override
    public String closeDoor() {
        return "";
    }

    @Override
    public String openDoor() {
        return "";
    }

    @Override
    public String armDoor() {
        return "";
    }
}

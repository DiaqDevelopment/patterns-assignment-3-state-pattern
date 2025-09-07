package nl.hva.state;

import nl.hva.aircraft.AircraftDoor;

public class SlideDeployedState implements State {
    private AircraftDoor aircraftDoor;

    public SlideDeployedState(AircraftDoor aircraftDoor) {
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

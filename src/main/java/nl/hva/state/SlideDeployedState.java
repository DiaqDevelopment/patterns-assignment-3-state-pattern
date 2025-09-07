package nl.hva.state;

public class SlideDeployedState implements State {

    @Override
    public String lockDoor() {
        return slideDeployed();
    }

    @Override
    public String closeDoor() {
        return slideDeployed();
    }

    @Override
    public String openDoor() {
        return slideDeployed();
    }

    @Override
    public String armDoor() {
        return slideDeployed();
    }

    @Override
    public String toString() {
        return Messages.SLIDE_DEPLOYED;
    }
}

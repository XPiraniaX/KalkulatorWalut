package state;

public class InvalidState implements InputState {
    public boolean valid(String text) {
        return false;
    }
}

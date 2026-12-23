package uz.pdp.seances.exceptions;

public class SeanceNotFoundException extends RuntimeException {
    public SeanceNotFoundException(String message) {
        super(message);
    }
}

package uz.pdp.seances.exceptions;

public class SeanceFullException extends RuntimeException {
    public SeanceFullException(String message) {
        super(message);
    }
}

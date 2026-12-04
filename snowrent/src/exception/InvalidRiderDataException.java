package exception;

public class InvalidRiderDataException extends RuntimeException {
    public InvalidRiderDataException(String texte) {
        super(texte);
    }
}

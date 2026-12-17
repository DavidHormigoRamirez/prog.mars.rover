package exception;

public class PilaIsFullException extends RuntimeException {
    public PilaIsFullException() {
        super("La pila esta llena");
    }
}

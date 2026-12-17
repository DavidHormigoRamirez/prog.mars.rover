package exception;

public class PilaIsEmptyException extends RuntimeException {

    public PilaIsEmptyException() {
        super("La pila no tiene piezas");
    }
    
}

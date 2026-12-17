package exception;

public class BateriaAgotadaException extends RuntimeException {
    public BateriaAgotadaException() {
        super("Bateria agotada");
    }
    
}

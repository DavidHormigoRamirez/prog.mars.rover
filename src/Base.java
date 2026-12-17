import exception.PilaIsEmptyException;

public class Base extends Terreno {

    private int piezaSiguiente;
    public Base() {
        super(Terreno.BASE,true);
        this.piezaSiguiente = 1;
        
    }

    @Override
    public void alPisar(Rover rover) {
        // Al pisar va a intentar des
        try {
            do {
                int pieza = rover.mostrar();
                if (pieza == piezaSiguiente) {
                    rover.soltar();
                    piezaSiguiente++;
                }
            } while (true);

        }
        catch (PilaIsEmptyException ex) {

        }
    }
    
}

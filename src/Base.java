import exception.PilaIsEmptyException;

public class Base extends Terreno {

    private int piezaSiguiente;
    public Base() {
        super(Terreno.BASE,true);
        this.piezaSiguiente = 1;
    }

    @Override
    public Terreno alPisar(Rover rover) {
        boolean exit = false;
        // Al pisar va a intentar desapilar
        try {
            do {
                int pieza = rover.mostrar();
                if (pieza == piezaSiguiente) {
                    rover.soltar();
                    piezaSiguiente++;
                }
                else {
                    exit = true;
                }
            } while (!exit);
            return this;

        }
        catch (PilaIsEmptyException ex) {
            return this;
        }
    }

    public int getPiezaSiguiente() {
        return piezaSiguiente;
    }
    
}

public class Base extends Terreno {

    public Base() {
        super(Terreno.BASE + " H " + RESET,true);
        
    }

    @Override
    public void alPisar(Rover rover) {
        // Do nothing
    }
    
    
}

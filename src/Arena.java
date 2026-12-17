public class Arena extends Terreno {

    public Arena() {
        super(Terreno.TERRENO_NORMAL, true);
    }

    @Override
    public Terreno alPisar(Rover rover) {
        return this;
        
    }

    
}

public class Roca extends Terreno {

    public Roca() {
        super(Terreno.ROCA,false);
    }
    @Override
    public Terreno alPisar(Rover rover) {
        
        rover.hacerDanio(5);
        return this;
    }
    
    
}

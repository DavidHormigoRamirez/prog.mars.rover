public class Roca extends Terreno {

    public Roca() {
        super(Terreno.ROCA,false);
    }
    @Override
    public void alPisar(Rover rover) {
        
        rover.hacerDanio(5);
    }
    
    
}

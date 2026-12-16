public class Bateria extends Terreno {

    private boolean recogida;
    public Bateria() {
        super(Terreno.BATERIA+" B "+Terreno.RESET, true);
        recogida = false;
    }
    @Override
    public void alPisar(Rover rover) {
        recogida = true;
        rover.sumarBateria(8);
    }

    @Override
    public String getSimbolo() {
        if (recogida) {
            return Terreno.TERRENO_NORMAL+" . "+RESET;
        }
        else{
            return super.getSimbolo();
        }
    }
    
    
}

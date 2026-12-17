public class Bateria extends Terreno {

    private boolean recogida;
    public Bateria() {
        super(Terreno.BATERIA, true);
        recogida = false;
    }
    @Override
    public Terreno alPisar(Rover rover) {
        if (!recogida) {
        recogida = true;
        rover.sumarBateria(8);
        // Se convierte en arena
        return new Arena();
        }
        return this;
    }

    @Override
    public String getSimbolo() {
        if (recogida) {
            return Terreno.TERRENO_NORMAL;
        }
        else{
            return super.getSimbolo();
        }
    }
    
    
}

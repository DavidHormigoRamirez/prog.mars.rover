public class Pieza extends Terreno{

    boolean recogida;
    private int numero;

    public Pieza(int numero) {
        super(COLOR_PIEZA + " " + numero + " " + RESET, true);
        this.numero = numero;
        recogida = false;
    }

    @Override
    public String getSimbolo() {
        if (!recogida)
            return super.getSimbolo();
        else
            return TERRENO_NORMAL;
    }

    @Override
    public Terreno alPisar(Rover rover) {
        // Se convierte en Arena
        if (!recogida) {
            recogida = true;
            rover.recoger(numero);
            return new Arena();
        }
        return this;
        
    }
    
    
}

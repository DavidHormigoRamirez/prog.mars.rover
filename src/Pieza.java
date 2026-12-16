public class Pieza extends Terreno{

    boolean recogida;
    private int numero;

    public Pieza(int numero) {
        super(PIEZA + " " + numero + " " + RESET, true);
        this.numero = numero;
        recogida = false;
    }

    @Override
    public String getSimbolo() {
        if (!recogida)
            return super.getSimbolo();
        else
            return TERRENO_NORMAL + " . " + RESET;
    }

    @Override
    public void alPisar(Rover rover) {
        recogida = true;
        rover.recoger(numero);
    }
    
    
}

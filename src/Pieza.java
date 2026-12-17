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
    public void alPisar(Rover rover) {
        recogida = true;
        rover.recoger(numero);
    }
    
    
}

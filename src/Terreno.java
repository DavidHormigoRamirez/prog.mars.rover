public abstract class Terreno {

    public static final String RESET = "\u001B[0m";

    // Terreno marciano (fondo terracota/óxido + punto en tono arena)
    public static final String TERRENO_NORMAL = "\u001B[48;5;130m\u001B[38;5;216m . " + RESET;
    public static final String ROCA = "\u001B[48;5;52m\u001B[38;5;130m # " + RESET;      // Roca rojiza oscura
    public static final String INESTABLE    = "\u001B[48;5;130m\u001B[1;38;5;196m O " + RESET;   // O roja brillante
    public static final String BATERIA   = "\u001B[48;5;130m\u001B[1;38;5;46m B " + RESET;    // B verde neón
    public static final String BASE      = "\u001B[48;5;236m\u001B[1;93m H " + RESET;         // H amarilla sobre base oscura
    // COLORES: símbolo del robot en gris plata manteniendo el fondo de Marte
    public static final String COLOR_ROBOT = "\u001B[48;5;130m\u001B[1;38;5;252m";
    public static final String COLOR_PIEZA = "\u001B[48;5;27m\u001B[1;97m"; 
    
    private String simbolo;
    private boolean transitable;

    public Terreno(String simbolo, boolean transitable) {
        this.simbolo = simbolo;
        this.transitable = transitable;
    }

    public abstract Terreno alPisar(Rover rover);

    public boolean esTransitable() {
        return transitable;
    }

    public String getSimbolo() {
        return simbolo;
    }
}
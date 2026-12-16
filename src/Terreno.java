public abstract class Terreno {

public static final String RESET = "\u001B[0m";

// Terreno marciano (fondo terracota/óxido + punto en tono arena)
// Si lo quieres más anaranjado cambia 130 por 166; más oscuro/rojizo: 94 o 124
public static final String TERRENO_NORMAL = "\u001B[48;5;130m\u001B[38;5;216m";

// Alternativa: solo el símbolo del robot en gris plata manteniendo el fondo de Marte
public static final String ROBOT = "\u001B[48;5;130m\u001B[1;38;5;252m";

// Piezas de la nave (fondo azul intenso + número blanco en negrita)
public static final String PIEZA = "\u001B[48;5;27m\u001B[1;97m";

// Extras opcionales para mantener la estética sobre Marte
public static final String ROCA = "\u001B[48;5;52m\u001B[38;5;130m";      // Roca rojiza oscura
public static final String INESTABLE    = "\u001B[48;5;130m\u001B[1;38;5;196m";   // T roja brillante
public static final String BATERIA   = "\u001B[48;5;130m\u001B[1;38;5;46m";    // B verde neón
public static final String BASE      = "\u001B[48;5;236m\u001B[1;93m";         // H amarilla sobre base oscura

    private String simbolo;
    private boolean esTransitable;

    public Terreno(String simbolo, boolean esTransitable) {
        this.simbolo = simbolo;
        this.esTransitable = esTransitable;
    }

    public abstract void alPisar(Rover rover);

    public String getSimbolo() {
        return simbolo;
    }

    public boolean isEsTransitable() {
        return esTransitable;
    }
}
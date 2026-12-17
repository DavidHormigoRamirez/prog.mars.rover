public class Rover {
    public static final char ESTE = 'E';
    public static final char OESTE = 'O';
    public static final char SUR = 'S';
    public static final char NORTE = 'N';
    public static final int MAX_BATERIA = 40;

    private PilaPiezas piezas;
    private int columna;
    private  int bateria;
    public int getColumna() {
        return columna;
    }

    public int getFila() {
        return fila;
    }
    private int fila;
    private char orientacion;

    public Rover(int columna,int fila) {
        this.columna = columna;
        this.fila = fila;
        this.orientacion = ESTE;
        this.bateria = 35;
        this.piezas = new PilaPiezas(4);
    }

    public boolean tieneBateria() {
        return this.bateria > 0;
    }

    public void girarIzquierda() {
        this.bateria--;
        // N -> O -> S -> E
        switch (this.orientacion) {
            case NORTE -> this.orientacion = OESTE;
            case OESTE -> this.orientacion = SUR;
            case SUR -> this.orientacion = ESTE;
            case ESTE -> this.orientacion = NORTE;
        }

    }

        public void girarDerecha() {
            this.bateria--;
        // N -> E -> S -> O
            switch (this.orientacion) {
                case NORTE -> { this.orientacion = ESTE; }
                case ESTE -> { this.orientacion = SUR; }
                case SUR ->  { this.orientacion = OESTE; }
                case OESTE -> { this.orientacion = NORTE; }
            
        }

    }

    public void sumarBateria(int bateria) {
        if (this.bateria + bateria > MAX_BATERIA)
            this.bateria = bateria;
        else
            this.bateria += bateria;
    }

    
    private int columnaPotencial() {
        if (orientacion==SUR || orientacion==NORTE)
            return this.columna;
        if (orientacion==OESTE)
            return this.columna - 1;
        return this.columna + 1;
    }

    public Coordenada getCoordenadaPotencial() {
        return new Coordenada(this.filaPotencial(), this.columnaPotencial());

    }

    
    private int filaPotencial() {
        if (orientacion==ESTE || orientacion==OESTE)
            return this.fila;
        if (orientacion==SUR)
            return this.fila + 1;
        return this.fila - 1;
    }
    public void avanzar() {
        if (bateria - 1 <= 0) {
            throw new RuntimeException("Bateria consumida");
        }

        this.bateria = this.bateria -1;
        if (this.orientacion == SUR) {
            this.fila++;
        }
        if (this.orientacion == NORTE) {
            this.fila--;
        }
        if (this.orientacion == ESTE) {
            this.columna++;
        }
        if (this.orientacion == OESTE) {
            this.columna--;
        }
    }


    public String getSimbolo() {
        String simbolo = " > ";
        switch (orientacion) {
            case ESTE -> {simbolo = " > ";}
            case OESTE -> {simbolo = " < ";}
            case NORTE -> {simbolo = " ^ ";}
            case SUR -> {simbolo = " v ";}
        }
        return Terreno.COLOR_ROBOT + simbolo + Terreno.RESET;
    }
    public void hacerDanio(int danio) {

        this.bateria -= danio;
    }

    public void recoger(int numero) {
        this.piezas.push(numero);
    }

    public int soltar() {
        return this.piezas.pop();
    }

    public int mostrar() {
        return this.piezas.peek();
    }

    @Override
    public String toString() {
        String representacion = "";
        representacion += "Bateria " + this.bateria + "/" + MAX_BATERIA + "\n";
        representacion += "Piezas " + this.piezas + "\n";
        return representacion;
    }
}

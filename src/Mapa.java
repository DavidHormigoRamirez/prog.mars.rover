import java.util.Random;
public class Mapa {

    private Rover rover;
    private Terreno[][] terreno;

    public Mapa(Rover rover,int tamanio) {
        this.terreno = new Terreno[tamanio][tamanio];
        this.rover = rover;
        
        
        colocarBase();
    
        colocarRocas(8);
        colocarInestable(6);
        colocarBaterias(5);
        colocarPiezas(4);
        colocarTerreno();
    }

    public void avanzarRover() {
        if (puedeAvanzar()) {
            rover.avanzar();
            Terreno t = terreno[rover.getFila()][rover.getColumna()].alPisar(this.rover);
            terreno[rover.getFila()][rover.getColumna()] = t;
        }
    }

    public void soltarPieza() {
        int columna = rover.getColumna();
        int fila = rover.getFila();
        if (terreno[fila][columna] instanceof Arena) {
            int pieza = rover.soltar();
            terreno[fila][columna] = new Pieza(pieza);
        }
    }

    public boolean puedeAvanzar() {

        if (!this.rover.tieneBateria())
            return false;
       
        Coordenada potencial = rover.getCoordenadaPotencial();
        int fila = potencial.getFila();
        int columna = potencial.getColumna();
       
        // fuera de rango
        if (columna < 0 || fila < 0 || fila > terreno.length || columna > terreno.length) {
            return false;
        }

        Terreno casilla = terreno[fila][columna];
        return casilla.esTransitable();
    }

    
    private void colocarPiezas(int piezas) {
        Random rand = new Random();
        int pieza = 1;
        do {
            int x = rand.nextInt(terreno.length);
            int y = rand.nextInt(terreno[x].length);

           if (terreno[x][y] == null) {
              terreno[x][y] = new Pieza(pieza);
              
              pieza++;
           }

        } while(pieza <= piezas);

    }

    private void colocarBaterias(int piezas) {
        Random rand = new Random();
        int bateria = 0;
        do {
            int x = rand.nextInt(terreno.length);
            int y = rand.nextInt(terreno[x].length);

           if (terreno[x][y] == null) {
              terreno[x][y] = new Bateria();
              //terreno[x][y].alPisar(rover);
              bateria++;
           }

        } while(bateria < piezas);

    }

    private void colocarInestable(int piezas) {
        Random rand = new Random();
        int inestable = 0;
        do {
            int x = rand.nextInt(terreno.length);
            int y = rand.nextInt(terreno[x].length);

           if (terreno[x][y] == null) {
              terreno[x][y] = new Inestable();
              inestable++;
           }

        } while(inestable < piezas);

    }

    private void colocarTerreno() {
        for (int i = 0; i < terreno.length; i++) {
            for (int j = 0; j < terreno[i].length; j++) {
                if (terreno[i][j]==null)
                    terreno[i][j] = new Arena();
            }
            
        }
    }

    private void colocarBase() {
        terreno[0][0] = new Base();

    }

    private void colocarRocas(int piezas) {
        Random rand = new Random();
        int rocas = 0;
        do {
            int x = rand.nextInt(terreno.length);
            int y = rand.nextInt(terreno[x].length);

            
            if ((x == 0 && y == 0) || (x==0 && y==1) || (x==1 && y==0)){
                
            }
            else {
                if (terreno[x][y] == null) {
                    terreno[x][y] = new Roca();
                    rocas++;
                }
            }

        } while(rocas < piezas);

        
    }

    @Override
    public String toString() {
        StringBuilder builder = new StringBuilder();
        Base base = (Base) terreno[0][0];

        builder.append(rover);
        builder.append("Pieza siguiente: ").append(base.getPiezaSiguiente()).append("\n");
        
        for (int i = 0; i < terreno.length; i++) {
            if (i == 0) {
                builder.append("   ");
                for (int j = 0; j < terreno[i].length; j++) {
                    builder.append(" ").append(j).append(" ");
                }
                builder.append("\n");
            }
            

            for (int j = 0; j < terreno[i].length; j++) {
                    if (j == 0) {
                        builder.append(" ").append(i).append(" ");
                    }
                    if (rover.getColumna() == j && rover.getFila() == i) {
                        builder.append(rover.getSimbolo());
                    }
                    else {
                        builder.append(terreno[i][j].getSimbolo());
                    }
            }
            builder.append("\n");

        }
        return  builder.toString();
    }

    public boolean piezasColocadas() {
        return ((Base) terreno[0][0]).getPiezaSiguiente() > 4;
    }
    
}

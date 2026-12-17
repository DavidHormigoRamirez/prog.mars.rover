public class PilaPiezas {
    
    private int piezas[];
    int cabeza;
    public PilaPiezas(int size) {
        this.piezas = new int[size];
        this.cabeza = -1;
    }

    public void push(int pieza) {
        if (this.cabeza >= piezas.length) {
            // TODO esta lleno, excepcion
        }
        cabeza++;
        piezas[cabeza] = pieza;
        
    }

    public int pop() {

        if (cabeza < 0) {
            // Esta vacio
        }
        int pieza = piezas[cabeza--];
        return pieza;
        
    }

    public int peek() {
       if (cabeza < 0) {
            // Esta vacio
        }
        int pieza = piezas[cabeza];
        return pieza;
    }

    @Override
    public String toString() {
        
        if (cabeza < 0)
            return "[]";
        String representacion = "[ ";

        for (int i = 0; i <= cabeza; i++) {
            representacion += piezas[i];
            if (i < cabeza) {
                representacion += ", ";
            }
            else{
                representacion += " ]";
            }
        }
        return  representacion;
    }
}

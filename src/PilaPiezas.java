import exception.PilaIsEmptyException;
import exception.PilaIsFullException;

public class PilaPiezas {
    
    private int piezas[];
    int cabeza;
    public PilaPiezas(int size) {
        this.piezas = new int[size];
        this.cabeza = -1;
    }

    public void push(int pieza) throws PilaIsFullException {
        if (this.cabeza >= piezas.length) {
           throw new PilaIsFullException();
        }
        cabeza++;
        piezas[cabeza] = pieza;
        
    }

    public int pop() throws PilaIsEmptyException {

        if (cabeza < 0) {
            throw new PilaIsEmptyException();
        }
        int pieza = piezas[cabeza--];
        return pieza;
        
    }

    public int peek() {
       if (cabeza < 0) {
            throw new PilaIsEmptyException();
        }
        int pieza = piezas[cabeza];
        return pieza;
    }

    @Override
    public String toString() {
        
        if (cabeza < 0)
            return "[]";
        String representacion = "[ ";

        for (int i = cabeza; i >= 0; i--) {
            representacion += piezas[i];
            if (i >0) {
                representacion += ", ";
            }
            else{
                representacion += " ]";
            }
        }
        return  representacion;
    }
}

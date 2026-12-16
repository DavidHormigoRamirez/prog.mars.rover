public class Inestable extends Terreno {
    private boolean estaOculto;
    public boolean isEstaOculto() {
        return estaOculto;
    }



    public void setEstaOculto(boolean estaOculto) {
        this.estaOculto = estaOculto;
    }


    public Inestable() {
        super(Terreno.INESTABLE+" O "+Terreno.RESET, true);
        estaOculto = true;
    }
    
    @Override
    public void alPisar(Rover rover) {
        rover.hacerDanio(4);
        this.estaOculto = false;
    }

    @Override
    public String getSimbolo() {
        if (estaOculto) {
            return Terreno.TERRENO_NORMAL+" . "+Terreno.RESET;
        }
        else 
        {
            return super.getSimbolo();
        }
    }

    

    
    
}

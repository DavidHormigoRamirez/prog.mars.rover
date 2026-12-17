public class Inestable extends Terreno {
    private boolean estaOculto;
    public boolean isEstaOculto() {
        return estaOculto;
    }



    public void setEstaOculto(boolean estaOculto) {
        this.estaOculto = estaOculto;
    }


    public Inestable() {
        super(Terreno.INESTABLE, true);
        estaOculto = true;
    }
    
    @Override
    public Terreno alPisar(Rover rover) {
        rover.hacerDanio(4);
        this.estaOculto = false;
        return this;
    }

    @Override
    public String getSimbolo() {
        if (estaOculto) {
            return Terreno.TERRENO_NORMAL;
        }
        else 
        {
            return super.getSimbolo();
        }
    }

    

    
    
}

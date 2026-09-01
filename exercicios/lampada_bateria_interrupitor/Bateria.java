//package acd.projetos.exercicios.lampada_bateria_interrupitor;

public class Bateria {
    private int carga;

    public Bateria()
    {
        carga = 100;
    }

    public boolean temCarga()
    {
        if (carga > 0)
            return true;
        return false; 
    }

    public void consumir()
    {
        carga -= 10;
    }

    
}

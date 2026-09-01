//package acd.projetos.exercicios.lampada_bateria_interrupitor;

public class Lampada 
{
    private boolean acesa;
    private Bateria bateria;

    public Lampada(Bateria batt)
    {
        bateria = batt;
        acesa = false;
    }

    public boolean estado_batt()
    {
        return bateria.temCarga();
    }
    
    public boolean estado()
    {
        return acesa;
    }

    public void atualzar(boolean circuito)
    {
        if (circuito && bateria.temCarga())
        {
            this.bateria.consumir();
            this.acesa = true;
        }
        else
            this.acesa = false;
    }

}

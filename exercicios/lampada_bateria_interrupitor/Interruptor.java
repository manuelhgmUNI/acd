//package acd.projetos.exercicios.lampada_bateria_interrupitor;
import java.util.Vector;

//import acd.projetos.exercicios.interrupitor.src.lampada;

public class Interruptor 
{   
    private Vector<Lampada> lampada;
    private boolean ligado;

    public Interruptor()
    {
        this.ligado = false;
        this.lampada = new Vector<Lampada>();
    }

    public void addLampada(Lampada l)
    {
        this.lampada.add(l);
    }
    public boolean estado()
    {
        return ligado;
    }

    public void fecha()
    {
        for (Lampada i: lampada)
        {
            i.atualzar(false);
        }
        this.ligado = false;
    }

    public void abrir()
    {
        for (Lampada i: lampada)
        {
            i.atualzar(true);
        }
        this.ligado = true;
    }
    public static void main(String[] args) 
    {
        Lampada lampada = new Lampada(new Bateria());
        Interruptor interruptor = new Interruptor();
        interruptor.addLampada(lampada);

        for (int i = 0 ; i <= 11 ; i++)
        {
            interruptor.abrir();
            System.out.println("I "+interruptor.estado());
            System.out.println("L "+lampada.estado());
            interruptor.fecha();
            System.out.println("I "+interruptor.estado());
            System.out.println("L "+lampada.estado());
            System.out.println("B "+lampada.estado_batt()+"\n");
        }
    }
}

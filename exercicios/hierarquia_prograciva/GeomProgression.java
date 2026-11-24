//package acd.projetos.exercicios.hierarquia_prograciva;

public class GeomProgression extends Progression
{
    protected long base;
    
    GeomProgression(long base)
    {
        super();
        this.base = base;
        this.first = 1;
        this.cur = first;
    }

    GeomProgression()
    {
        this(2);
    }

    protected long nextValue()
    {
        cur *= base;
        return cur;
    }

    protected void printProgression(int n)
    {
        firstValue();
        for (int i = 0 ; i <= n; i++, nextValue())
            System.out.print(cur+" ");
        System.out.println();
    }

}

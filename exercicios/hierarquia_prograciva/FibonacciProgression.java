//package acd.projetos.exercicios.hierarquia_prograciva;

public class FibonacciProgression extends Progression
{
    protected long prev;
    FibonacciProgression(long v1, long v2)
    {
        super();
        this.first = v1;
        this.prev = v2;
    }

    FibonacciProgression()
    {
        this(0, 1);
    }

    protected long nextValue() {
        long temp = prev;
        prev = cur;
        cur += temp;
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

//package acd.projetos.exercicios.hierarquia_prograciva;

public class ArithProgression extends Progression
{
    protected long inc;

    ArithProgression(long inc, long first)
    {
        super();
        this.first = first;
        this.inc = inc;
    }

    ArithProgression(long inc)
    {
        this(1,0);
    }

    ArithProgression()
    {
        this(1);
    }

    protected long nextValue()
    {
        cur += inc;
        return cur;
    }

    void printProgression(int n)
    {
        firstValue();
        for (int i = 0 ; i <= n; i++, nextValue())
            System.out.print(cur+" ");
        System.out.println();
    }

    public static void main(String[] args) {
        ArithProgression test = new  ArithProgression( 2, 2);
        test.printProgression(10);
    }
}

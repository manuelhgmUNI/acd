//package acd.projetos.exercicios.hierarquia_prograciva;

abstract class Progression 
{
    protected long first, cur;

    Progression()
    {
        first = 0;
        cur = 0;
    }

    protected long firstValue()
    {
        cur = first;
        return this.first;
    }

    protected long nextValue()
    {
        cur += 1;
        return cur;
    }

    abstract void printProgression(int n);
    /*{
        System.out.println(firstValue());
        for (int i = 1 ; i < n; i++, nextValue())
        {
            System.out.print(cur);
        }
    } */
}

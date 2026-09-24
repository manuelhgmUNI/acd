//package acd.projetos.exercicios.algoritimos.quickshort;
public class quicksort 
{
    quicksort(int A, int p, int r)
    {
        if (p<r)
        {
            int q = particiona(A, p, r);
            quicksort(A, p, q-1);
            quicksort(A, q+1, r);
        }
    }
    
    
}

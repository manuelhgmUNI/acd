import java.util.Arrays;
import java.util.Scanner;

public class Data {

    private int a, m, d;
    static int[] trinta = {4, 6, 9, 11};

    private boolean is_bisexto(int la)
    {
        if(((( la % 4 == 0) && (la % 100 != 0)) || (la % 400 == 0)))
            return true;
        return false;
    }

    private boolean validar_data(int la, int lm, int ld)
    {
        if (ld < 0 || lm < 0 || la < 0 || ld > 31 || lm > 12)
            return false;
        if (!((Arrays.stream(trinta).anyMatch(n -> n == lm)) && ld > 30))
            return false;
        if (lm == 2)
        {
            if (is_bisexto(la))       
                if(ld > 29)
                    return false;
            if(ld > 28)
                return false;
        }
        return true;
    }

    public void cosntrutordata()
    {
        int la; int lm; int ld;
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("data: ");
        ld = scanner.nextInt();
        System.out.print("/");
        lm = scanner.nextInt();
        System.out.print("/");
        la = scanner.nextInt();

        scanner.close();
        if(validar_data(la, lm, ld))
        {
            d = ld;
            m = lm;
            a = la;
        }
        else
        {
            System.out.println("data invalida "+ld+"/"+lm+"/"+la);
        }
        
    }
    public static void main(String[] args) 
    {
        Data data = new Data();
        data.cosntrutordata();
    }
}

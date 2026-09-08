public class Test_hcv 
{
    public static void main(String[] args) 
    {
        
        Vehicle veiculo = new Vehicle(5, 10, 1000);
        Truck caminhao = new Truck(2, 300, 1000, 3000);
        
        if (veiculo.addPassenger(new Pessoa("joao")) == 1)
            System.err.println("erro na adição de pessoa a Vehicle");
        else System.out.println("pessoa adicionada com sucesso!\npassageiros: "+veiculo.getpassagers());
        
        System.out.println("fuelcap: "+veiculo.getFuelCap());
        System.out.println("metros por galão: "+veiculo.getmpg());

        caminhao.addPassenger(new Pessoa("sofia"));
        System.out.println("passageiros: "+caminhao.getpassagers());
        System.out.println("fuelcap: "+caminhao.getFuelCap());
        System.out.println("mpg: "+caminhao.getmpg());
        System.out.println("cargocap: "+caminhao.getcargocap());

    }
    
}

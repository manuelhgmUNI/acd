public class interruptor
{
    public lampada obj;
    
    public void abrir_circuito()
    {
        obj.on();
    }

    public void fecha_circuito()
    {
        obj.off();
    }

    public void alternar_interruptor()
    {
        if (obj.estado() == false)
        {
            obj.on();
        }
        else
        {
            obj.off();
        }
    }


    public static void main(String[] args) {
        interruptor interuptu = new interruptor();
        interuptu.obj = new lampada();
        System.out.println(interuptu.obj.estado());
        interuptu.abrir_circuito();
        System.out.println(interuptu.obj.estado());
        interuptu.fecha_circuito();
        System.out.println(interuptu.obj.estado());
    }
}

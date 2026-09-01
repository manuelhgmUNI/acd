public class Lampada 
{
    private boolean status;

    public void on()
    {
        status = true;
    }

    public void off()
    {
        status = false;
    }

    public boolean estado()
    {
        return status;
    }
    public static void main(String[] args) 
    {
        lampada lamp = new lampada();
        System.out.println(lamp.estado());
        lamp.on();
        System.out.println(lamp.estado());
    } 
}

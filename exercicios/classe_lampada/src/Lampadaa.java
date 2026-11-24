public class Lampadaa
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
        Lampadaa lamp = new Lampadaa();
        System.out.println(lamp.estado());
        lamp.on();
        System.out.println(lamp.estado());
    } 
}

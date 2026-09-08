public class Truck extends Vehicle
{
    float cargocap; 

    Truck(int passcap, float fuelcap, float mgp, float cargocap)
    {
        super(passcap, fuelcap, mgp);
        this.cargocap = cargocap;
    }

    public float getcargocap()
    {
        return cargocap;
    }
    public void setcargocap(float newcargocap)
    {
        this.cargocap = newcargocap;
    }

    


}
public class Vehicle
{
    private Pessoa[] passenger;
    private int passcap;
    private int passcnt;
    private float fuelcap;
    private float mpg;

    public Vehicle(int passcap, float fcap, float mpg)
    {
        this.passenger = new Pessoa[passcap];
        this.passcap = passcap;
        this.fuelcap = fcap;
        this.mpg = mpg;
        this.passcnt = 0;
    }


    public int addPassenger(Pessoa passenger)
    {
        if (this.passcnt < passcap)
        {
            this.passenger[this.passcnt] = passenger;
            this.passcnt++;
        }
        else
            return 1;
        return 0;
    }

    public Pessoa rmvPassenger()
    {
        if(passcap == 0)
            return null;
        
        this.passcnt--;

        Pessoa temp = this.passenger[this.passcnt];
        this.passenger[this.passcnt] = null;
        return temp;
    }

    public String getpassagers()
    {
        StringBuilder nomes = new StringBuilder();
        for (int i = 0; i < this.passcnt; i++)
        {
            nomes.append(passenger[i].getNome());
        }
        return nomes.toString();
    }

    public void setFuelCap(float fuelcap)
    {
        this.fuelcap = fuelcap;
    }

    public float getFuelCap()
    {
        return this.fuelcap;
    }

    public void setMpg(float mpg)
    {
        this.mpg = mpg;
    }

    public float getmpg()
    {
        return this.mpg;
    }    
}
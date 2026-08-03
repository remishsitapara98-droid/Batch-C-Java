public class Thermostat
{
    private String location;
    private int startTemp;
    private static final int MIN=16;
    private static final int MAX=30;
    private static int activeCount=0;

    Thermostat(String location,int startTemp)
    {
        this.location=location;
        if(startTemp>=MIN && startTemp<=MAX)
        {
          this.startTemp=startTemp;
        }
        else
        {
           this. startTemp=22;
        }
        activeCount++;
    }

    Thermostat(String location)
    {
        this(location,22);
    }
      void  raise()
    {
        if(startTemp<MAX)
        {
            startTemp++;

        }
        else
        {
            System.out.println("Already at Maximum");
        }
       
    }
    
    void lower()
    {
        if(startTemp>MIN)
        {
            startTemp--;

        }
        else
        {
            System.out.println("Already at Minimum");
        }
    }

    public int getActiveCount() {
        return activeCount;
    }

    public int getStartTemp() {
        return startTemp;
    }

      
    public static void main(String[] args)
    {
        Thermostat t1=new Thermostat("Home",23);
        Thermostat t2=new Thermostat("Home");


      for(int i=1;i<=10;i++)
      {
         t1.raise();

        System.out.println("Temp is" +t1.getStartTemp());

      }

      for(int i=1;i<=20;i++)
      {
         t1.lower();

        System.out.println("Temp is" +t1.getStartTemp());

      }

        System.out.println("Active count is" +t1.getActiveCount());
      


    }
}


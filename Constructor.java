public class Constructor
{
    int Speed;
    int  Seat;
    int  Tyre;
    int calculate;
    
    void Swift()
    {
    

        Speed = 100;
        Seat = 6;
        Tyre = 4;
        calculate = Speed * Seat * Tyre;
         System.out.print(calculate);
    }
    public static void main(String args[])
    {
        Constructor obj = new Constructor();
        obj.Swift();
       
    }
}
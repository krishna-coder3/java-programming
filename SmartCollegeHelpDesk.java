import java.util.Scanner;
public class SmartCollegeHelpDesk
{
    void Cat()
    { byte x = 1;
        int a = 10;
        long b = a;
        double c = b;


        System.out.println(c);
        System.out.println(x);

    }
     void hari()
    {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the value :-");
        int a = sc.nextInt();
        for(int i = 1; i<=a; i++)
        {
            for(int j = 1; j<=i; j++)
            {
                System.out.print("*");
            }
            System.out.println("");
        }


    }
    public static void main(String args[])
    {
        SmartCollegeHelpDesk sc = new SmartCollegeHelpDesk(); //class obj = new class();
        sc.Cat(); //obj.method call
    
        sc.hari();
    
            }
}
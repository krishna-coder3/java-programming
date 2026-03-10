import java.util.Scanner;

public class Marks
{
  //Student add total marks and check condition his student even number or odd position
  void Student()
  {
    System.out.print("please enter the number:-");
    Scanner sc = new Scanner(System.in);
    int math = sc.nextInt();
    System.out.print("please enter the number:-");
    int science = sc.nextInt();
    System.out.print("please enter the number:-");
    int english = sc.nextInt();
     System.out.print("please enter the number:-");
    int hindi = sc.nextInt();
     System.out.print("please enter the number:-");
    int SST = sc.nextInt();
    int Total = math+science+english+hindi+SST;
    System.out.println("One Student Total number:- "+Total);

    if(Total%2==0)
    {
      System.out.print("Student take the Even Position:-"+Total );
      
    }
    else
    {
      System.out.print("Student take the Odd Position:-"+Total%2);
    }

  }

  public static void main(String args[])
  {
      Marks obj = new Marks();
      obj.Student();

  }
}
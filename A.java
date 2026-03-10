public  class A 
{
  public static void main(String[] args)
  {
    int n = 4;
    for(int i = n; i <= 1; i++)
    {
      for(int j = 1; j <= i; j++)
      {
        System.out.print("*");
      }
      System.out.println();
    }
  }
}


Shorthand Operator

int a = 5;
Scanner input = new Scanner(System.in);
int x1 = input.nextInt();
a = a + x1;
System.out.println("enetr the first numbber :-"+a);
int x2 = input.nextInt();
a = a + x2;
System.out.println("enetr the first numbber:-" +a);
int x3 = input.nextInt();
a = a + x3;
System.out.println("enetr the first numbber:-" +a);
int x4 = input.nextInt();
a = a + x4;
System.out.println("enetr the first numbber:-" +a);

}
}
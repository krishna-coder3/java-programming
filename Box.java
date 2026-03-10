import java.util.Scanner;
class Box
{
	public static void main(String [] args)
{	
	Scanner sc = new Scanner(System.in);
	System.out.print("enter the value first:-");
	int a = sc.nextInt();
	System.out.print("enter the value Second1:-");

	int b = sc.nextInt();
	for(int i = 1; i<=a; i++) //outer loop enter column
	{
		for(int j = 1; j<= b; j++)
						 //inner loop enter the row
	{	if(i == 1 || j == 1 || i == a || j == b)
{
		System.out.print("*");
		
	}	
		else {		
		System.out.print(" ");
			}
}
		System.out.println();

}
}
}

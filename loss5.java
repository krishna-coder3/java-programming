// import java.util.Scanner;
// public  class loss5 
// {
//   public static void main(String[] args)
//   {
//     int age[] = {30,40,77,45,35};
//     // age = new int [5];
//     // age[0] = 30;
//     // age[1] = 40;
//     // age[2] = 77;
//     // age[3] = 45;
//     // age[4] = 35;
//     for(int  i = 0; i<age.length; i++)
//     {
//       System.out.println("Total Number of All Age:-" +age[i]);
//     }
//     Scanner sc = new Scanner(System.in);
//     System.out.print("Enter the age Number:-");
//     int n = sc.nextInt();
//     System.out.print("people Age:-"+ age[n]);
//   }
// }
// class loss5{ 
// public static void main(String[] args) {
//     String arr[] = {"Ankit","Boss","Charu","Dharm","Etendra"};
//     for (String t:arr)
//      { 
// System.out.println(t); 
// } 
// } 
// } 


//     public static void main(String[] args){

//         int[][]arr = { { 1, 2 }, 
//                        	{ 3, 7 } };
      
// 		System.out.println("a[1][1] : " + arr[1][1]);
//     }
// }

import java.util.Scanner;
 class loss5
{
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter value of n: ");
        int n = sc.nextInt();

        int[] arr = new int[n - 1];

        System.out.println("Enter " + (n - 1) + " elements:");
        int sum = 0;

        for (int i = 0; i < n - 1; i++) {
            arr[i] = sc.nextInt();
            sum += arr[i];
        }

        int totalSum = n * (n + 1) / 2;
        int missingNumber = totalSum - sum;

        System.out.println("Missing Number is: " + missingNumber);

        sc.close();
    }
}

// Output:- 
// Enter value of n: 5
// Enter 4 elements:
// 1 2 3 5
// Missing Number is: 4
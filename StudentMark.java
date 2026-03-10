
public  class  StudentMark{

    // public static void main(String[]args)
    // {
    //    int[][] myArr =  new int[2][3];
    //    myArr[0][0] = 9;
    //    int [][] arr = {{1,2,3},{4,4,7}};
    //    System.out.print(arr[1].length);

    public static void main(String []args)
    {

System.out.println("Welcome to Array sum and Average:");
int[] numArray = ArrayUtility.inputArray();
long sum = sum(numArray);
long avg = average(numArray);
System.out.println("Sum of the number is "+sum);
System.out.println("Average of the numbers is "+ avg);


}
public static long sum(int[] numArray)
{ long sum = 0;

    for(int i = 0; i< numArray.length; i++)
    {
        sum += numArray[i];
    }

    return sum;
}
public static long average(int[] numArray)
{ long sum = sum(numArray);

    return (int) (sum/numArray.length);

}
}
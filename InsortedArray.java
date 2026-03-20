class InsortedArray
{
    public static void main(String[] args) {
        System.out.println("welcome to array Sorting Check  post\n");
        int[] numArr = Arrayuti.inputArray(); // this is Arrayutility class method  matlab ye class dusri he isase join he 
        boolean isInc = isIncreasing(numArr);
        boolean isDec = isDecreasing(numArr);
        if(isInc || isDec)
        {
            System.out.println("your array is sorted");

        }
        else
        {
            System.out.println("your array is not sorted");
        }
    }
    public static boolean isDecreasing(int[] numArr)
    {
     for(int i = 1; i<numArr.length; i++)
     {
        if(numArr[i] > numArr[i-1])
        {
            return false;
        }
       
     }
      return true;
    }
    public static boolean isIncreasing(int[] numArr)
    {
     for(int i = 1; i<numArr.length; i++)
     {
        if(numArr[i] < numArr[i-1])
        {
            return false;
        }
       
     }
      return true;
    }
}


    

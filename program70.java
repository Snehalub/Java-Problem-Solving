import java.util.Scanner;

class ArrayX
{
    public int Summation(int Arr[][])
    {
        int iRow = 0;
        int iCol = 0;
        int iSum = 0;

        for(iRow = 0; iRow < Arr.length; iRow++)
        {
            for(iCol = 0; iCol < Arr[iRow].length; iCol++)
            {
                iSum = iSum + Arr[iRow][iCol];
            }
        }
        return iSum;
    }
}
class program70
{
    public static void main(String A[])
    {
        Scanner sobj = new Scanner(System.in);
        int iRow = 0;
        int iCol = 0;
        int iSizeRow = 0;
        int iSizeCol = 0;
        int iRet = 0;

        System.out.println("Enter number of rows :");
        iSizeRow = sobj.nextInt();

       int[][] Brr = new int[iSizeRow][];

       for(iRow = 0; iRow < Brr.length; iRow++)
       {
        System.out.println("Enter number of columns for row "+ iRow + " :");
        iSizeCol = sobj.nextInt();
        Brr[iRow] = new int[iSizeCol];
       }

       System.out.println("Enter the elements :");
        for(iRow = 0; iRow < Brr.length; iRow++)
        {
            for(iCol = 0; iCol < Brr[iRow].length; iCol++)
            {
                Brr[iRow][iCol] = sobj.nextInt();
            }
        }

       // System.out.println("Elements of the jagged array are : ");
       /*  for(iRow = 0; iRow < Brr.length; iRow++)
        {
            for(iCol = 0; iCol < Brr[iRow].length; iCol++)
            {
                System.out.println(Brr[iRow][iCol]);
            }
        }

        Brr = null;
        System.gc();*/
        ArrayX aobj = new ArrayX();
        iRet = aobj.Summation(Brr);
        System.out.println("Summation is : "+iRet);
    }
}
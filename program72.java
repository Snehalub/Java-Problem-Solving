import java.util.Scanner;

class ArrayX
{
    public static int Multiplication(int Arr[][])
    {
        int iRow;
        int iCol;
        int iMul = 1;

        for(iRow = 0; iRow < Arr.length; iRow++)
        {
            for(iCol = 0; iCol < Arr[iRow].length; iCol++)
            {
                iMul = iMul * Arr[iRow][iCol];
            }
        }
        return iMul;
    }
}
class program72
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

        System.out.println("Enter number of columns :");
        iSizeCol = sobj.nextInt();


       int[][] Brr = new int[iSizeRow][iSizeCol];

       System.out.println("Enter the elements :");
        for(iRow = 0; iRow < Brr.length; iRow++)
        {
            for(iCol = 0; iCol < Brr[iRow].length; iCol++)
            {
                Brr[iRow][iCol] = sobj.nextInt();
            }
        }

        //System.out.println("Elements of the array are : ");
       /*  for(iRow = 0; iRow < Brr.length; iRow++)
        {
            for(iCol = 0; iCol < Brr[iRow].length; iCol++)
            {
                System.out.println(Brr[iRow][iCol]);
            }
        }

        Brr = null;
        System.gc();*/
        iRet = ArrayX.Multiplication(Brr);
        System.out.println("Multiplication is : "+iRet);
    }
}
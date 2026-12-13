import java.util.Scanner;

class ArrayX
{
    public static int Maximum(int Arr[][])
    {
        int iRow = 0;
        int iCol = 0;
        int iMax = Arr[0][0];

        for(iRow = 0; iRow < Arr.length; iRow++)
        {
            for(iCol = 0; iCol < Arr[iRow].length; iCol++)
            {
                if(Arr[iRow][iCol] > iMax)
                {
                    iMax = Arr[iRow][iCol];
                }
            }
        }
        return iMax;
    }
}
class program73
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

       // System.out.println("Elements of the array are : ");
       /*  for(iRow = 0; iRow < Brr.length; iRow++)
        {
            for(iCol = 0; iCol < Brr[iRow].length; iCol++)
            {
                System.out.println(Brr[iRow][iCol]);
            }
        }

        Brr = null;
        System.gc();*/
        iRet = ArrayX.Maximum(Brr);
        System.out.println("Maximum value is : "+iRet);
    }
}
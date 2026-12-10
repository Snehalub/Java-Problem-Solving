import java.util.Scanner;

class ArrayX
{
    public static int Summation(int Arr[])
    {
        int iCnt = 0;
        int iSum = 0;

        for(iCnt = 0; iCnt < Arr.length; iCnt++)
        {
            iSum = iSum + Arr[iCnt];
        }
        return iSum;
    }
}
class program65
{
    public static void main(String A[])
    {
        Scanner sobj = new Scanner(System.in);
        int iLength = 0;
        int iCnt = 0;
        int iRet = 0;

        System.out.println("Enter number of elements :");
        iLength = sobj.nextInt();

       int Brr[] = new int[iLength];

       System.out.println("Enter the elements :");
        for(iCnt = 0; iCnt < Brr.length; iCnt++)
        {
            Brr[iCnt] = sobj.nextInt();
        }

       // ArrayX aobj = new ArrayX();
        iRet = ArrayX.Summation(Brr);
        System.out.println("Summation is : "+iRet);

        Brr = null;
        System.gc();
    }
}
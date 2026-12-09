import java.util.Scanner;

class program62
{
    public static int Summmation(int Arr[])
    {
        int iCnt = 0;
        int iSum = 0;

        for(iCnt = 0; iCnt < Arr.length; iCnt++)
        {
            iSum = iSum + Arr[iCnt];
        }
        return iSum;
    }
    public static void main(String A[])
    {
        Scanner sobj = new Scanner(System.in);

        int iRet = 0;
        int iCnt = 0;
        int iLength = 0;

        System.out.println("Enter number of elements :");
        iLength = sobj.nextInt();

        int Brr[] = new int[iLength];

        System.out.println("Enter the elements :");
        for(iCnt = 0; iCnt < Brr.length; iCnt++)
        {
            Brr[iCnt] = sobj.nextInt();
        }

        iRet = Summmation(Brr);

        System.out.println("Summation is : "+iRet);

        Brr = null;
        System.gc();

    }
}
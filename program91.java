import java.util.Scanner;

class program91
{
    public static int Factorial(int n)
    {
        int iFact = 1;
        for(int i = 1; i <= n; i++ )
        {
            
            iFact = iFact * i;
        }
        return iFact;
    }
    public static void main(String A[])
    {
        Scanner sobj = new Scanner(System.in);
        int iValue = sobj.nextInt();

        int iRet = Factorial(iValue);
        System.out.println(iRet);
    }
}
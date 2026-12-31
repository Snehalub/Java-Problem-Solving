import java.util.*;
class program99 {
    public static void pattern10(int n) {
        for(int i = 1; i <= n; i++)
        {
            for(int j = 1; j <= i; j++)
            {
                System.out.print("*");
            }
             System.out.println();
        }

        for(int i = n-1; i >= 1; i--)
        {
            for(int j = i; j > 0; j--)
            {
                System.out.print("*");
            }
             System.out.println();
        }
       
    }
    public static void main(String A[])
    {
        Scanner sobj = new Scanner(System.in);
        int iValue = sobj.nextInt();

        pattern10(iValue);
    }
}
import java.util.*;
class program102 {
    public static void pattern13(int n) {
        int iCnt = 1;
        for(int i = 1; i <= n; i++)
        {
            for(int j = 1; j <= i; j++)
            {
                System.out.print(iCnt + " ");
                iCnt++;
            }
            System.out.println();
        }
    }
    public static void main(String A[])
    {
        Scanner sobj = new Scanner(System.in);
        int iValue = sobj.nextInt();

        pattern13(iValue);
    }
}
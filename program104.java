import java.util.*;
class program104 {
    public static void pattern15(int n) {
        char ch = '\0';
        int j = 1;
        for(int i = 1; i <= n; i++)
        {
            for(j = n,ch = 'A'; j >= i; j--,ch++)
            {
                System.out.print(ch +" ");
                //ch++;
                
            }
            System.out.println();
        }
    }
    public static void main(String A[])
    {
        Scanner sobj = new Scanner(System.in);
        int iValue = sobj.nextInt();

        pattern15(iValue);
    }
}
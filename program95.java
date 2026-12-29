import java.util.*;
class program95 {
    public static void pattern8(int n) {

        for(int i = n; i >= 0; i--)
        {
            for(int j = n-i; j >= 0; j--)
            {
                System.out.print(" ");
            }
            for(int j = 2*i+1; j > 0; j--)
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

        pattern8(iValue);
    }
}
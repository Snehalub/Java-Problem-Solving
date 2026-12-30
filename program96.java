import java.util.*;
class program96 {
    public static void pattern7(int n) {
        for(int i = 0; i < n; i++)
        {
            for(int j = 0; j < n-i-1; j++)
            {
                System.out.print(" ");
            }
            for(int j = 0; j < 2*i+1; j++)
            {
                System.out.print("*");
            }

        System.out.println();
        }
    }

        public static void pattern8(int n) 
        {

        for(int i = n-1; i >= 0; i--)
        {
            for(int j = 0; j < n-i-1; j++)
            {
                System.out.print(" ");
            }
            for(int j = 0; j < 2*i+1; j++)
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

        pattern7(iValue);
        pattern8(iValue);
    }
}
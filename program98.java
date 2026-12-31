import java.util.Scanner;

class program98
{
     public static void pattern21(int n) {
        int i = 1, j = 1;
        
        for(i = 1; i <= n; i++)
        {
            if(i == 1 || i == n)
            {
                System.out.print("*");
            }
            else
            {
                System.out.print(" ");
            }
            for(j = 1; j <= n; j++)
            {
                if(j == 1 || j == n)
                {
                    System.out.print("*");
                }
                else
                {
                    System.out.print(" ");
                }
            }
            System.err.println();
        }

    }
    public static void main(String[] args) {
        Scanner sobj = new Scanner(System.in);
        int iValue = sobj.nextInt();
        
        pattern21(iValue);
    }
}

import java.util.Scanner;

class program88
{
    public static int getGCD(int a, int b)
    {
        while ((b != 0))
        {
            int temp = b;
            b = a%b;
            a = temp;  
        }
        int ans = a;
        return ans;
    }
    public static void main(String A[])
    {
        System.out.println(getGCD(18,12));
    }
}
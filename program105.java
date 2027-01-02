import java.util.*;
class program105 {
    public static void pattern16(int n) {
        char ch = '\0';
        int j = 1,i = 1;
        for(i = 1, ch = 'A'; i <= n; i++,ch++)
        {
            for(j = 1; j <= i; j++)
            {
                System.out.print(ch + "");
                //ch++;
                
            }
            System.out.println();
        }
    }
    public static void main(String A[])
    {
        Scanner sobj = new Scanner(System.in);
        int iValue = sobj.nextInt();

        pattern16(iValue);
    }
}
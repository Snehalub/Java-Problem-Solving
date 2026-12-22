import java.util.Scanner;

class program81
{
    public static void main(String A[])
    {
        Scanner sobj = new Scanner(System.in);

        String str = "\0";
        String rev = "";

        System.out.println("Enter the value of string :");
        str = sobj.nextLine();
 
        for(int i = str.length() - 1; i >= 0; i--)
        {
            char ch = str.charAt(i);
            rev = rev + ch;

        }    
            if(str.equals(rev))
            {
                System.out.println("String is palindrome");
            }
            else
            {
                System.out.println("String is not palindrome");
            }
    }
}
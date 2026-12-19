import java.util.Scanner;

class StringX
{
    public void CheckPalindrome(String str)
    {
        String reverse = "";
        for(int i = str.length()-1; i >= 0; i--)
        {
            char ch = str.charAt(i);
            reverse = reverse + ch;
        }    

            if(str.equals(reverse))
            {
                System.out.println("String is palindrome");
            }
            else
            {
                System.out.println("String is not palindrome");
            }
    }
}
class program80
{
    public static void main(String A[])
    {
        Scanner sobj = new Scanner(System.in);
        StringX strobj = new StringX();
        String data = new String();
        
        System.out.println("Enter String : ");
        data = sobj.nextLine();

        strobj.CheckPalindrome(data);

    }
}
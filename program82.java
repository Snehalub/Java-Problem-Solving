import java.util.Scanner;
class StringX
{
    public boolean CheckPalindrome(String str)
    {
        boolean bFlag = false;
        String rev = "";
        for(int i = str.length() - 1; i >= 0; i--)
        {
            char ch = str.charAt(i);
            rev = rev + ch;
        }
        if(str.equals(rev))
        {
            bFlag = true;
        }
        else
        {
            bFlag = false;
        }
        return bFlag;
    }
}
class program82
{
    public static void main(String A[])
    {
        Scanner sobj = new Scanner(System.in);
        StringX strobj = new StringX();
        String data = new String();
        
        System.out.println("Enter String : ");
        data = sobj.nextLine();
        
        boolean bRet = strobj.CheckPalindrome(data);

        if(bRet == true)
        {
            System.out.println("String is palindrome");
        }

        else
        {
            System.out.println("String is not palindrome");
        }

    }
}
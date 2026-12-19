import java.util.Scanner;

class StringX
{
    public String RevString(String str) 
    {
        String reverse = "";

        for(int i = str.length() - 1; i >= 0; i--)
        {
            char ch = str.charAt(i);
            reverse = reverse + ch;
        }
        return reverse;
    }
}
class program79
{
    public static void main(String A[])
    {
        Scanner sobj = new Scanner(System.in);
        StringX strobjX = new StringX();
        String data = null;

        System.out.println("Enter String : ");
        data = sobj.nextLine();

        String iRet = strobjX.RevString(data);

        System.out.println(iRet);
        
    }
}
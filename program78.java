import java.util.Scanner;

class StringX
{
    public int CountVowel(String str)
    {
        int i = 0;
        int iCount = 0;

        for(i = 0; i < str.length(); i++)
        {
            char ch = str.charAt(i);

            if(ch == 'A' || ch == 'E' || ch == 'I' || ch == 'O' || ch == 'U' || ch == 'a' || ch == 'e' ||
                ch == 'i'|| ch == 'o' || ch == 'u')
                {
                    iCount++;
                }
        }
        return iCount;
    }
}
class program78
{
    public static void main(String A[])
    {

        Scanner sobj = new Scanner(System.in);
        String data = null;
        StringX strobj = new StringX();
        int iRet = 0;

        System.out.println("Enter String : ");
        data = sobj.nextLine();

        iRet = strobj.CountVowel(data);

        System.out.println(iRet);
    }
}
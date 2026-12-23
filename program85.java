import java.util.Scanner;

class program85
{
    public static void main(String A[])
    {
        Scanner sobj = new Scanner(System.in);
        System.out.println("Enter a number : ");
        //int iNo = 0;
        int iDigit = 0;
        int iRev = 0;
        int iNo = sobj.nextInt();
        int iTemp = iNo;

        while(iNo != 0)
        {
            iDigit = iNo % 10;
            iRev = (iRev * 10) + iDigit;
            iNo = iNo / 10;
        }
        System.out.println(iRev);

        if(iTemp == iRev)
        {
            System.out.println("Number is palindrome");
        }
        else
        {
            System.out.println("Number is not palindrome");
        }
    }
}